package com.logos.leetcode.dayquestion2026.Dec;

public class M12D08 {

    /**
     * 2256. 最小平均差
     * <a href="https://leetcode.cn/problems/minimum-average-difference/description/"/>
     */

    class Solution {
        public int minimumAverageDifference(int[] nums) {
            int n = nums.length;
            long total = 0;
            for (int x : nums) {
                total += x;
            }

            long minDiff = total / n;
            int ans = n - 1;
            long s = 0;
            for (int i = n - 1; i > 0; i--) {
                s += nums[i];
                long diff = Math.abs((total - s) / i - s / (n - i));
                if (diff <= minDiff) {
                    minDiff = diff;
                    ans = i - 1;
                }
            }

            return ans;
        }
    }

}
