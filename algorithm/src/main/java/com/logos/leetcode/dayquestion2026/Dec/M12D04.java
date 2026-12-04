package com.logos.leetcode.dayquestion2026.Dec;

public class M12D04 {

    /**
     * 3884. 双端字符匹配
     * <a href="https://leetcode.cn/problems/first-matching-character-from-both-ends/description/"/>
     */
    
    class Solution {
        public int firstMatchingIndex(String S) {
            char[] s = S.toCharArray();
            int n = s.length;
            for (int i = 0; i <= n / 2; i++) {
                if (s[i] == s[n - 1 - i]) {
                    return i;
                }
            }
            return -1;
        }
    }
    
}
