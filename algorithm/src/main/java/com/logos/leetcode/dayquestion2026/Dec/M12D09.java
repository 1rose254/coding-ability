package com.logos.leetcode.dayquestion2026.Dec;

public class M12D09 {

    /**
     * 2301. 替换字符后匹配
     * <a href="https://leetcode.cn/problems/match-substring-after-replacement/description/"/>
     */

    class Solution {
        public boolean matchReplacement(String S, String Sub, char[][] mappings) {
            boolean[][] canReplace = new boolean['z' + 1]['z' + 1];
            for (char[] p : mappings) {
                canReplace[p[0]][p[1]] = true;
            }
            char[] s = S.toCharArray();
            char[] sub = Sub.toCharArray();
            next:
            for (int i = 0; i <= s.length - sub.length; i++) {
                for (int j = 0; j < sub.length; j++) {
                    char ch = s[i + j];
                    if (sub[j] != ch && !canReplace[sub[j]][ch]) {
                        continue next;
                    }
                }
                return true;
            }
            return false;
        }
    }

}
