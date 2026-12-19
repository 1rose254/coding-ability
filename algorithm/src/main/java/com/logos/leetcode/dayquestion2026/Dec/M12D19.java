package com.logos.leetcode.dayquestion2026.Dec;

public class M12D19 {

    /**
     * 1961. 检查字符串是否为数组前缀
     * <a href="https://leetcode.cn/problems/check-if-string-is-a-prefix-of-array/description/"/>
     */
    class Solution {
        public boolean isPrefixString(String s, String[] words) {
            int sum = 0;
            for (String word : words) {
                sum += word.length();
                if (sum > s.length() || !word.equals(s.substring(sum - word.length(), sum))) {
                    return false;
                }
                if (sum == s.length()) {
                    return true;
                }
            }
            return false;
        }
    }

}
