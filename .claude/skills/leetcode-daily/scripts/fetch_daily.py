#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Fetch a LeetCode CN daily question and write readable artifacts.

Usage:
    python fetch_daily.py                    # today's daily question
    python fetch_daily.py --id 1961          # resolve by frontend problem number
    python fetch_daily.py --slug two-sum     # resolve by title slug
    python fetch_daily.py --date 2026-12-19  # override the date used for naming

Artifacts are written to <repo>/algorithm/target/daily/ (question.json and
question.md). The target output directory can be overridden with --out-dir.
"""

from __future__ import annotations

import argparse
import html
import json
import re
import subprocess
import sys
import time
import urllib.error
import urllib.request
from datetime import datetime, timedelta, timezone
from pathlib import Path

GRAPHQL_URL = "https://leetcode.cn/graphql/"
HEADERS = {
    "Content-Type": "application/json",
    "Referer": "https://leetcode.cn/",
    "Origin": "https://leetcode.cn",
    "User-Agent": (
        "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 "
        "(KHTML, like Gecko) Chrome/126.0 Safari/537.36"
    ),
}
BEIJING = timezone(timedelta(hours=8))
MONTH_DIRS = {
    1: "Jan",
    2: "Feb",
    3: "Mar",
    4: "Apr",
    5: "May",
    6: "Jun",
    7: "Jul",
    8: "Aug",
    9: "Sep",
    10: "Oct",
    11: "Nov",
    12: "Dec",
}
DIFFICULTY_CN = {"Easy": "简单", "Medium": "中等", "Hard": "困难"}

TODAY_QUERY = """
query todayRecord {
  todayRecord {
    date
    question {
      questionFrontendId
      title
      titleSlug
      translatedTitle
      difficulty
    }
  }
}
"""

LIST_QUERY = """
query problemsetQuestionList(
  $categorySlug: String
  $limit: Int
  $skip: Int
  $filters: QuestionListFilterInput
) {
  problemsetQuestionList(
    categorySlug: $categorySlug
    limit: $limit
    skip: $skip
    filters: $filters
  ) {
    questions {
      frontendQuestionId
      title
      titleCn
      titleSlug
      difficulty
    }
  }
}
"""

DETAIL_QUERY = """
query questionData($titleSlug: String!) {
  question(titleSlug: $titleSlug) {
    questionFrontendId
    title
    translatedTitle
    titleSlug
    difficulty
    content
    translatedContent
    exampleTestcases
    sampleTestCase
    metaData
    hints
    topicTags {
      name
      translatedName
      slug
    }
    codeSnippets {
      lang
      langSlug
      code
    }
  }
}
"""


def reconfigure_stdio() -> None:
    for stream in (sys.stdout, sys.stderr):
        try:
            stream.reconfigure(encoding="utf-8", errors="replace")
        except (AttributeError, ValueError):
            pass


def graphql(query: str, variables: dict | None = None) -> dict:
    body = json.dumps(
        {"query": query, "variables": variables or {}},
        ensure_ascii=False,
    ).encode("utf-8")
    last_error: Exception | None = None
    for attempt in range(3):
        request = urllib.request.Request(
            GRAPHQL_URL, data=body, headers=HEADERS, method="POST"
        )
        try:
            with urllib.request.urlopen(request, timeout=25) as response:
                raw = response.read().decode("utf-8")
            payload = json.loads(raw)
            if payload.get("errors"):
                messages = "; ".join(
                    str(item.get("message", item)) for item in payload["errors"]
                )
                raise RuntimeError(f"LeetCode GraphQL 返回错误: {messages}")
            return payload.get("data") or {}
        except (urllib.error.URLError, TimeoutError, OSError, json.JSONDecodeError) as exc:
            last_error = exc
            if attempt < 2:
                time.sleep(1.5 * (attempt + 1))
    raise RuntimeError(f"请求 leetcode.cn 失败（请检查网络）: {last_error}")


def fetch_today_record() -> tuple[str, dict]:
    data = graphql(TODAY_QUERY)
    records = data.get("todayRecord") or []
    if not records:
        raise RuntimeError("LeetCode 未返回今日每日一题记录")
    record = records[0]
    question = record.get("question") or {}
    return str(record.get("date") or ""), question


def get_json(url: str) -> dict:
    last_error: Exception | None = None
    for attempt in range(3):
        request = urllib.request.Request(url, headers=HEADERS, method="GET")
        try:
            with urllib.request.urlopen(request, timeout=25) as response:
                raw = response.read().decode("utf-8")
            return json.loads(raw)
        except (urllib.error.URLError, TimeoutError, OSError, json.JSONDecodeError) as exc:
            last_error = exc
            if attempt < 2:
                time.sleep(1.5 * (attempt + 1))
    raise RuntimeError(f"请求 {url} 失败（请检查网络）: {last_error}")


def resolve_slug_by_id(number: str) -> str:
    number = str(number).strip()
    for skip in (0, 20):
        data = graphql(
            LIST_QUERY,
            {
                "categorySlug": "",
                "limit": 20,
                "skip": skip,
                "filters": {"searchKeywords": number},
            },
        )
        node = data.get("problemsetQuestionList") or {}
        for item in node.get("questions") or []:
            if str(item.get("frontendQuestionId", "")).strip() == number:
                return str(item["titleSlug"])
    try:
        data = get_json("https://leetcode.cn/api/problems/all/")
        for item in data.get("stat_status_pairs") or []:
            stat = item.get("stat") or {}
            if str(stat.get("frontend_question_id", "")).strip() == number:
                slug = stat.get("question__title_slug")
                if slug:
                    return str(slug)
    except RuntimeError:
        pass
    raise RuntimeError(
        f"未找到题号 {number}，请改用 --slug（如 two-sum）或题目链接"
    )


def fetch_question_detail(slug: str) -> dict:
    data = graphql(DETAIL_QUERY, {"titleSlug": slug})
    question = data.get("question")
    if not question:
        raise RuntimeError(f"未找到题目 slug={slug}，请确认题目链接是否正确")
    return question


def html_to_text(raw: str) -> str:
    if not raw:
        return ""
    text = raw
    text = re.sub(r"<br\s*/?>", "\n", text, flags=re.IGNORECASE)
    text = re.sub(r"<pre[^>]*>", "\n```\n", text, flags=re.IGNORECASE)
    text = re.sub(r"</pre>", "\n```\n", text, flags=re.IGNORECASE)
    text = re.sub(r"<li[^>]*>", "\n- ", text, flags=re.IGNORECASE)
    text = re.sub(r"</(?:p|div|h[1-6]|tr|ul|ol)>", "\n", text, flags=re.IGNORECASE)
    text = re.sub(r"</t[dh]>", " | ", text, flags=re.IGNORECASE)
    text = re.sub(r"<[^>]+>", "", text)
    text = html.unescape(text)
    text = re.sub(r"[ \t]+\n", "\n", text)
    text = re.sub(r"\n{3,}", "\n\n", text)
    return text.strip()


def parse_date(value: str | None, fallback: str) -> str:
    if value:
        try:
            datetime.strptime(value, "%Y-%m-%d")
        except ValueError as exc:
            raise RuntimeError(f"--date 格式应为 YYYY-MM-DD，收到: {value}") from exc
        return value
    if fallback:
        return fallback
    return datetime.now(BEIJING).strftime("%Y-%m-%d")


def find_repo_root() -> Path:
    try:
        result = subprocess.run(
            ["git", "rev-parse", "--show-toplevel"],
            capture_output=True,
            text=True,
            encoding="utf-8",
            timeout=5,
            check=False,
        )
        if result.returncode == 0 and result.stdout.strip():
            return Path(result.stdout.strip())
    except (OSError, subprocess.SubprocessError):
        pass
    return Path.cwd()


def build_markdown(payload: dict) -> str:
    lines = [
        f"# {payload['number']}. {payload['translatedTitle']}",
        "",
        f"- 日期: {payload['date']}",
        f"- 难度: {payload['difficultyCn']} ({payload['difficulty']})",
        f"- 链接: {payload['url']}",
        f"- 标签: {', '.join(payload['tags']) or '无'}",
        f"- 目标文件: {payload['targetPath']}",
        f"- Package: {payload['packageName']}",
        f"- 外层类名: {payload['className']}",
        "",
        "## Java 模板",
        "",
        "```java",
        payload["javaSignature"] or "// 未获取到 Java 模板",
        "```",
        "",
        "## 题目描述",
        "",
        payload["contentText"] or "（题目描述为空）",
        "",
    ]
    if payload.get("hints"):
        lines.append("## 提示")
        lines.append("")
        for hint in payload["hints"]:
            lines.append(f"- {html_to_text(str(hint))}")
        lines.append("")
    lines.append("## 样例输入（LeetCode exampleTestcases 原始格式）")
    lines.append("")
    lines.append("```text")
    lines.append(payload.get("exampleTestcases") or "")
    lines.append("```")
    lines.append("")
    return "\n".join(lines)


def main() -> int:
    reconfigure_stdio()
    parser = argparse.ArgumentParser(description="获取力扣中国站每日一题")
    parser.add_argument("--id", help="按题号获取（如 1961）")
    parser.add_argument("--slug", help="按 titleSlug 获取（如 two-sum）")
    parser.add_argument("--date", help="指定文件名使用的日期 YYYY-MM-DD")
    parser.add_argument("--out-dir", help="输出目录，默认为 <repo>/algorithm/target/daily")
    args = parser.parse_args()

    if args.id and args.slug:
        raise RuntimeError("--id 和 --slug 只能指定一个")

    record_date = ""
    slug = args.slug
    if not slug:
        if args.id:
            slug = resolve_slug_by_id(args.id)
        else:
            record_date, record_question = fetch_today_record()
            if not record_date:
                record_date = datetime.now(BEIJING).strftime("%Y-%m-%d")
            slug = record_question.get("titleSlug") or ""
            if not slug:
                raise RuntimeError("今日每日一题记录缺少 titleSlug")
    question = fetch_question_detail(slug)

    date_str = parse_date(args.date, record_date)
    date_obj = datetime.strptime(date_str, "%Y-%m-%d")
    year, month, day = date_obj.year, date_obj.month, date_obj.day
    month_dir = MONTH_DIRS[month]
    class_name = f"M{month:02d}D{day:02d}"
    package_name = f"com.logos.leetcode.dayquestion{year}.{month_dir}"
    target_path = (
        f"algorithm/src/main/java/com/logos/leetcode/dayquestion{year}/"
        f"{month_dir}/{class_name}.java"
    )

    number = str(question.get("questionFrontendId") or args.id or "").strip()
    title = str(question.get("title") or "").strip()
    translated_title = str(question.get("translatedTitle") or title).strip()
    slug = str(question.get("titleSlug") or slug).strip()
    difficulty = str(question.get("difficulty") or "").strip().capitalize()
    content_html = question.get("translatedContent") or question.get("content") or ""
    java_signature = ""
    for snippet in question.get("codeSnippets") or []:
        if snippet.get("langSlug") == "java":
            java_signature = snippet.get("code") or ""
            break

    raw_meta = question.get("metaData")
    meta_data = None
    if raw_meta:
        try:
            meta_data = json.loads(raw_meta)
        except json.JSONDecodeError:
            meta_data = raw_meta

    tags = []
    for tag in question.get("topicTags") or []:
        label = tag.get("translatedName") or tag.get("name") or tag.get("slug")
        if label:
            tags.append(str(label))

    payload = {
        "date": date_str,
        "year": year,
        "month": month,
        "day": day,
        "monthDir": month_dir,
        "className": class_name,
        "packageName": package_name,
        "targetPath": target_path,
        "number": number,
        "title": title,
        "translatedTitle": translated_title,
        "slug": slug,
        "difficulty": difficulty,
        "difficultyCn": DIFFICULTY_CN.get(difficulty, difficulty),
        "url": f"https://leetcode.cn/problems/{slug}/description/",
        "contentHtml": content_html,
        "contentText": html_to_text(content_html),
        "javaSignature": java_signature,
        "metaData": meta_data,
        "exampleTestcases": question.get("exampleTestcases") or "",
        "sampleTestCase": question.get("sampleTestCase") or "",
        "hints": question.get("hints") or [],
        "tags": tags,
    }

    repo_root = find_repo_root()
    out_dir = Path(args.out_dir) if args.out_dir else repo_root / "algorithm" / "target" / "daily"
    out_dir.mkdir(parents=True, exist_ok=True)
    json_path = out_dir / "question.json"
    md_path = out_dir / "question.md"
    json_path.write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding="utf-8")
    md_path.write_text(build_markdown(payload), encoding="utf-8")

    print(f"已获取 {date_str} 力扣每日一题")
    print(f"题号: {number}")
    print(f"中文标题: {translated_title}")
    print(f"英文标题: {title}")
    print(f"难度: {payload['difficultyCn']} ({difficulty})")
    print(f"题解链接: {payload['url']}")
    print(f"标签: {', '.join(tags) or '无'}")
    print(f"目标文件: {target_path}")
    print(f"Package: {package_name}")
    print(f"外层类名: {class_name}")
    print(f"可读文件: {md_path}")
    print(f"数据文件: {json_path}")
    return 0


if __name__ == "__main__":
    try:
        sys.exit(main())
    except RuntimeError as exc:
        print(f"错误: {exc}", file=sys.stderr)
        sys.exit(1)
