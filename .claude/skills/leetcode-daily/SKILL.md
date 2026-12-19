---
name: leetcode-daily
description: 自动完成力扣（LeetCode 中国站）每日一题：抓取当天题目，用 Java 编写最优解法，按本仓库 dayquestion 规范创建 M{MM}D{DD}.java，编译并用示例、边界与随机对拍验证，最后仅提交该文件。当用户说“每日一题”“力扣每日一题”“LeetCode daily”“做今天的力扣”“刷题打卡”“提交每日一题”，或指定题号/题解链接要求按每日一题流程完成，或输入 /leetcode-daily 时，使用本 skill。
---

# 力扣每日一题自动完成（leetcode-daily）

## 目标

每次触发本 skill 时，端到端完成一道力扣中国站题目并提交到本仓库：抓题 → 检查是否已完成 → 写题解 → 编译 → 验证 → git commit → 汇报。流程中不要中途询问用户，除非遇到无法自动解决的歧义（例如需要覆盖已提交的题解）。

## 仓库约定（必须严格遵守）

- 仓库根目录：始终用 `REPO_ROOT=$(git rev-parse --show-toplevel)` 定位，不要假设当前工作目录就是根目录。
- 文件路径：`algorithm/src/main/java/com/logos/leetcode/dayquestion{YYYY}/{Mon}/M{MM}D{DD}.java`
  - `{Mon}` 为 `Jan Feb Mar Apr May Jun Jul Aug Sep Oct Nov Dec`
  - 月和日两位数补零，例如 2026-12-19 对应 `dayquestion2026/Dec/M12D19.java`，2026-01-05 对应 `dayquestion2026/Jan/M01D05.java`
- package：`com.logos.leetcode.dayquestion{YYYY}.{Mon}`
- 外层类：`public class M{MM}D{DD}`
- `Solution` 必须是外层类中的非 public 内部类（LeetCode 风格），保留题目给出的 Java 方法签名和类名；设计类题目把 LeetCode 要求的类（如 `Cashier`、`LRUCache`）作为内部类。
- 辅助数据结构（线段树、并查集、Trie 等）也作为外层类的内部类，不要拆成单独文件。
- 树/链表题：题目签名用到 `TreeNode` / `ListNode` / `Node` 时，从 `com.logos.base` 导入；如果题目定义的 Node 形状与 `com.logos.base.Node` 不同（例如多叉树 `children`、图 `neighbors`），在外层类内部定义与 LeetCode 定义一致的内部类，避免与导入冲突。
- 类上方 Javadoc 固定格式（注意 `<a .../>` 自闭合）：

```java
    /**
     * {题号}. {中文标题}
     * <a href="https://leetcode.cn/problems/{slug}/description/"/>
     */
```

- Java 21 可用；显式导入并避免未使用的 import；4 空格缩进；不写 `main`、调试输出或测试代码；只在逻辑不直观处写简短注释（中文可以）。
- 完整文件模板：

```java
package com.logos.leetcode.dayquestion2026.Dec;

public class M12D19 {

    /**
     * 1961. 检查字符串是否为数组前缀
     * <a href="https://leetcode.cn/problems/check-if-string-is-a-prefix-of-array/description/"/>
     */
    class Solution {
        public boolean isPrefixString(String s, String[] words) {
            // ...
        }
    }

}
```

## 工作流程

### 1. 获取题目

先定位仓库根目录并运行抓题脚本。脚本会请求 leetcode.cn GraphQL，把题目信息写入 `algorithm/target/daily/question.json` 和 `question.md`：

```bash
REPO_ROOT=$(git rev-parse --show-toplevel)
python "$REPO_ROOT/.claude/skills/leetcode-daily/scripts/fetch_daily.py"
```

- 默认获取今天（中国时区）的每日一题。
- 用户指定题号时附加 `--id <题号>`；指定题解链接或 slug 时附加 `--slug <titleSlug>`；指定历史日期命名时附加 `--date YYYY-MM-DD`。
- 脚本若不在 `$REPO_ROOT/.claude/skills/leetcode-daily/scripts/fetch_daily.py`，改用本 skill 目录下的 `scripts/fetch_daily.py`（例如 `~/.claude/skills/leetcode-daily/scripts/fetch_daily.py`）。
- 运行后必须 Read `$REPO_ROOT/algorithm/target/daily/question.md` 完整阅读题目与 Java 模板；需要精确样例输入、`metaData` 或完整 HTML 时再 Read `$REPO_ROOT/algorithm/target/daily/question.json`。
- 如果脚本因网络失败：重试一次；仍失败可用 WebFetch 访问 `https://leetcode.cn/problemset/` 或用户提供的链接获取题面，但不要凭记忆编造题目。无法确定题目时停止并告知用户。

### 2. 判断是否已完成

脚本输出会给出目标文件、Package、外层类名。

- 检查目标文件是否存在：
  - 已存在且内容完整，并且已提交、工作区干净（`git log -1 --format=%h -- <目标文件>` 非空，且 `git status --porcelain -- <目标文件>` 为空）：告诉用户这道题已完成并给出 commit，流程结束，不要重复提交。
  - 已存在但只是空壳/未完成，或尚未提交：继续补全、验证并按需提交。
  - 已存在且已提交，但用户明确要求重做/覆盖：可以覆盖并按修复或重写流程处理；否则先询问用户。
- 先看一眼 `git status --short` 了解工作区状态；整个流程只操作目标文件，不碰用户其他改动。

### 3. 思考并编写题解

- 仔细阅读题目、约束、示例。根据数据范围选择能通过全部用例的最优算法（不要只满足样例），特别检查：
  - 数据范围与复杂度（例如 O(n²) 是否会超时）
  - 整数溢出（必要时用 `long`）、取模、负数、下标边界
  - 重复元素、空/单元素、最大规模、返回空数组/空列表等边界
- 按抓题结果给出的 Java 模板创建目标文件，严格套用上方的路径、package、外层类名、内部类和 Javadoc。中文标题用 `translatedTitle`，题号用 `number`，slug 用 `slug`。
- 设计题（如 `LRUCache`、`Cashier`）保留 LeetCode 要求的内部类以及全部构造器/方法签名，不要强行套 `Solution`。
- 写完自查：方法签名与模板一致；无多余类/文件；不引入仓库中不存在的依赖。

### 4. 编译

在 `algorithm` 目录执行：

```bash
cd "$REPO_ROOT/algorithm" && mvn -q -o compile
```

如果离线模式因依赖缓存缺失失败，去掉 `-o` 重试 `mvn -q compile`。必须零错误通过；报错就修改题解并重新编译。

### 5. 验证

测试代码只放在 `algorithm/target/verify/`（`target/` 已被 gitignore；不要提交测试代码，也不要污染源码目录）。每道题都要覆盖：

1. 题面全部示例；
2. 关键边界用例（最小/最大规模、重复值、0/负数、溢出边界、无解情况等）；
3. 算法较复杂（DP、贪心、图、双指针、单调栈等）的题目：在验证程序中写一个暴力解法作参照，用固定种子随机生成小规模输入，对拍 500~2000 组。

先创建目录 `mkdir -p "$REPO_ROOT/algorithm/target/verify"`。验证程序模板（类名用 `<外层类名>Verify`，package 与题解一致）：

```java
package com.logos.leetcode.dayquestion2026.Dec;

public class M12D19Verify {
    public static void main(String[] args) {
        M12D19.Solution s = new M12D19().new Solution();
        check(s.isPrefixString("iloveleetcode", new String[]{"i", "love", "leetcode", "apples"}), "example 1");
        check(!s.isPrefixString("iloveleetcode", new String[]{"apples", "i", "love", "leetcode"}), "example 2");
        // ... 补充边界用例 / 随机对拍
        System.out.println("ALL PASSED");
    }

    private static void check(boolean ok, String name) {
        if (!ok) {
            throw new AssertionError("FAILED: " + name);
        }
        System.out.println("PASS: " + name);
    }
}
```

- 设计题用 `new M11D30().new Cashier(...)` 实例化并依次调用方法。
- 数组比较用 `Arrays.equals` / `Arrays.deepEquals`；`TreeNode` / `ListNode` 返回值先序列化成字符串再比较；浮点数用误差范围比较。
- 编译并运行（Windows Git Bash 的 classpath 分隔符是 `;`；Linux/macOS 用 `:`）：

```bash
javac -encoding UTF-8 -cp "$REPO_ROOT/algorithm/target/classes" -d "$REPO_ROOT/algorithm/target/verify" "$REPO_ROOT/algorithm/target/verify/M12D19Verify.java"
java -cp "$REPO_ROOT/algorithm/target/classes;$REPO_ROOT/algorithm/target/verify" com.logos.leetcode.dayquestion2026.Dec.M12D19Verify
```

- 任何用例失败都必须修复题解并重新编译、重跑全部验证；不要把失败的代码提交。全部通过才进入提交步骤。

### 6. 提交 git

- 确认 `git status --short` 中只新增/修改了目标题解文件（`algorithm/target/` 下的产物不会出现在 status 里）。
- 从仓库根目录只提交目标文件，避免带上用户其他已暂存或未暂存的改动（`<目标文件>` 用仓库相对路径，例如 `algorithm/src/main/java/.../M12D19.java`）：

```bash
git add "<目标文件>"
git commit -m "feat(leetcode): 添加{题号}题{中文标题}的解法" -- "<目标文件>"
```

- 提交信息必须与历史一致，例如：`feat(leetcode): 添加1961题检查字符串是否为数组前缀的解法`。题号和中文标题之间不要加空格，使用抓取到的 `translatedTitle`；只写一行 subject，不加额外 body。
- 不要 `git push`，除非用户明确要求。
- 若 commit 失败（如 hook 报错），修复后重试；不要跳过 hooks，不要修改 git 配置。

### 7. 汇报

用中文向用户简要汇报：

- 题目：题号、中文标题、难度
- 文件路径
- 思路与复杂度（时间/空间）
- 验证结果（通过哪些示例、边界用例、对拍组数）
- commit hash 与提交信息

## 异常处理

- 找不到题号/slug：让用户提供题解链接或确认题号，不要猜测。
- 目标文件已存在但内容与本次题目不一致：先向用户确认是否覆盖，不要直接覆盖。
- 网络不可用：说明抓题失败原因，不生成虚假内容。
- 若某个验证步骤因缺少工具无法完成：明确告知用户跳过了什么，不要声称已验证通过。
