package com.logos.leetcode.dayquestion2026.Dec;

public class M12D13 {

    /**
     * 1844. 将所有数字用字符替换
     * <a href="https://leetcode.cn/problems/replace-all-digits-with-characters/description/"/>
     */
    
    class Solution {
        public String replaceDigits(String s) {
            char[] t = s.toCharArray();
            for (int i = 1; i < t.length; i += 2) {
                t[i] += t[i - 1] - '0';
            }
            return new String(t);
        }
    }

}
