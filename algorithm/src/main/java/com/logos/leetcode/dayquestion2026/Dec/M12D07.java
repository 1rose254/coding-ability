package com.logos.leetcode.dayquestion2026.Dec;

public class M12D07 {

    /**
     * 2086. 喂食仓鼠的最小食物桶数
     * <a href="https://leetcode.cn/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/description/"/>
     */

    class Solution {
        public int minimumBuckets(String hamsters) {
            char[] s = hamsters.toCharArray();
            int lastFood = -2;
            int ans = 0;
            for (int i = 0; i < s.length; i++) {
                if (s[i] == '.') {
                    continue;
                }
                if (lastFood == i - 1) {
                } else if (i < s.length - 1 && s[i + 1] == '.') {
                    lastFood = i + 1;
                    ans++;
                } else if (i > 0 && s[i - 1] == '.') {
                    ans++;
                } else {
                    return -1;
                }
            }
            return ans;
        }
    }

}
