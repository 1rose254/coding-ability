package com.logos.leetcode.dayquestion2027.Jan;

public class M01D02 {

    /**
     * 1796. 字符串中第二大的数字
     * <a href="https://leetcode.cn/problems/second-largest-digit-in-a-string/description/"/>
     */
    class Solution {
        public int secondHighest(String s) {
            boolean[] seen = new boolean[10];
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c >= '0' && c <= '9') {
                    seen[c - '0'] = true;
                }
            }
            int count = 0;
            for (int d = 9; d >= 0; d--) {
                if (seen[d] && ++count == 2) {
                    return d;
                }
            }
            return -1;
        }
    }

}
