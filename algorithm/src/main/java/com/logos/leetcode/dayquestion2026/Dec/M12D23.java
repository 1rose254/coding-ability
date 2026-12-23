package com.logos.leetcode.dayquestion2026.Dec;

import java.util.Arrays;

public class M12D23 {

    /**
     * 2262. 字符串的总引力
     * <a href="https://leetcode.cn/problems/total-appeal-of-a-string/description/"/>
     */
    class Solution {
        public long appealSum(String s) {
            int[] last = new int[26];
            Arrays.fill(last, -1);
            long ans = 0;
            long cur = 0;
            for (int i = 0; i < s.length(); i++) {
                int c = s.charAt(i) - 'a';
                cur += i - last[c];
                ans += cur;
                last[c] = i;
            }
            return ans;
        }
    }

}
