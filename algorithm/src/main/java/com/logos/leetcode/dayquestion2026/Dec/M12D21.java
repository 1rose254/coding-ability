package com.logos.leetcode.dayquestion2026.Dec;

public class M12D21 {

    /**
     * 2060. 同源字符串检测
     * <a href="https://leetcode.cn/problems/check-if-an-original-string-exists-given-two-encoded-strings/description/"/>
     */
    class Solution {
        private static final int OFFSET = 1000;

        private String s1;
        private String s2;
        private int n1;
        private int n2;
        private byte[][][] memo;

        public boolean possiblyEquals(String s1, String s2) {
            this.s1 = s1;
            this.s2 = s2;
            n1 = s1.length();
            n2 = s2.length();
            memo = new byte[n1 + 1][n2 + 1][2001];
            return dfs(0, 0, 0);
        }

        private boolean dfs(int i, int j, int diff) {
            if (i == n1 && j == n2) {
                return diff == 0;
            }
            int index = diff + OFFSET;
            if (memo[i][j][index] != 0) {
                return memo[i][j][index] == 1;
            }

            boolean res = false;
            if (diff == 0) {
                if (i < n1 && j < n2) {
                    char c1 = s1.charAt(i);
                    char c2 = s2.charAt(j);
                    if (isDigit(c1)) {
                        int val = 0;
                        for (int k = i; k < n1 && k < i + 3 && isDigit(s1.charAt(k)); k++) {
                            val = val * 10 + s1.charAt(k) - '0';
                            if (dfs(k + 1, j, val)) {
                                res = true;
                                break;
                            }
                        }
                    } else if (isDigit(c2)) {
                        int val = 0;
                        for (int k = j; k < n2 && k < j + 3 && isDigit(s2.charAt(k)); k++) {
                            val = val * 10 + s2.charAt(k) - '0';
                            if (dfs(i, k + 1, -val)) {
                                res = true;
                                break;
                            }
                        }
                    } else {
                        res = c1 == c2 && dfs(i + 1, j + 1, 0);
                    }
                }
            } else if (diff > 0) {
                // s1 比 s2 多出 diff 个尚未匹配的通配字符，用 s2 后续字符追赶
                if (j < n2) {
                    char c2 = s2.charAt(j);
                    if (isDigit(c2)) {
                        int val = 0;
                        for (int k = j; k < n2 && k < j + 3 && isDigit(s2.charAt(k)); k++) {
                            val = val * 10 + s2.charAt(k) - '0';
                            if (dfs(i, k + 1, diff - val)) {
                                res = true;
                                break;
                            }
                        }
                    } else {
                        res = dfs(i, j + 1, diff - 1);
                    }
                }
            } else {
                // s2 比 s1 多出 -diff 个尚未匹配的通配字符，用 s1 后续字符追赶
                if (i < n1) {
                    char c1 = s1.charAt(i);
                    if (isDigit(c1)) {
                        int val = 0;
                        for (int k = i; k < n1 && k < i + 3 && isDigit(s1.charAt(k)); k++) {
                            val = val * 10 + s1.charAt(k) - '0';
                            if (dfs(k + 1, j, diff + val)) {
                                res = true;
                                break;
                            }
                        }
                    } else {
                        res = dfs(i + 1, j, diff + 1);
                    }
                }
            }

            memo[i][j][index] = (byte) (res ? 1 : 2);
            return res;
        }

        private boolean isDigit(char c) {
            return c >= '0' && c <= '9';
        }
    }

}
