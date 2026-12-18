package com.logos.leetcode.dayquestion2026.Dec;

public class M12D18 {

    /**
     * 3500. 将数组分割为子数组的最小代价
     * <a href="https://leetcode.cn/problems/minimum-cost-to-divide-array-into-subarrays/description/"/>
     */

    class Solution {
        public long minimumCost(int[] nums, int[] cost, int k) {
            int n = nums.length;
            int[] s = new int[n + 1];
            for (int i = 0; i < n; i++) {
                s[i + 1] = s[i] + cost[i];
            }
            long[] f = new long[n + 1];
            int sumNum = 0;
            for (int i = 1; i <= n; i++) {
                sumNum += nums[i - 1];
                f[i] = Long.MAX_VALUE;
                for (int j = 0; j < i; j++) {
                    f[i] = Math.min(f[i], f[j] + (long) sumNum * (s[i] - s[j]) + k * (s[n] - s[j]));
                }
            }
            return f[n];
        }
    }
    
}
