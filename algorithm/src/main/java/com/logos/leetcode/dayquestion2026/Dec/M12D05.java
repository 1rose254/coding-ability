package com.logos.leetcode.dayquestion2026.Dec;

public class M12D05 {

    /**
     * 3561. 移除相邻字符
     * <a href="https://leetcode.cn/problems/resulting-string-after-adjacent-removals/description/"/>
     */

    class Solution {
        public String resultingString(String s) {
            StringBuilder st = new StringBuilder();
            for (char b : s.toCharArray()) {
                if (!st.isEmpty() && isConsecutive(b, st.charAt(st.length() - 1))) {
                    st.setLength(st.length() - 1);
                } else {
                    st.append(b);
                }
            }
            return st.toString();
        }

        private boolean isConsecutive(char x, char y) {
            int d = Math.abs(x - y);
            return d == 1 || d == 25;
        }
    }


}
