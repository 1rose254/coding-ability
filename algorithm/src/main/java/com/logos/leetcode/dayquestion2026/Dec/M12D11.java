package com.logos.leetcode.dayquestion2026.Dec;

public class M12D11 {

    /**
     * 3983. 一次替换后的子序列
     * <a href="https://leetcode.cn/problems/subsequence-after-one-replacement/description/"/>
     */
    class Solution {
        public boolean canMakeSubsequence(String S, String t) {
            if (S.length() > t.length()) {
                return false;
            }
            char[] s = S.toCharArray();
            int n = s.length;
            int j0 = 0;
            int j1 = 0;
            for (char ch : t.toCharArray()) {
                if (s[j1] == ch) {
                    j1++;
                }
                j1 = Math.max(j1, j0 + 1);
                if (s[j0] == ch) {
                    j0++;
                }
                if (j1 == n) {
                    return true;
                }
            }
            return false;
        }
    }

}
