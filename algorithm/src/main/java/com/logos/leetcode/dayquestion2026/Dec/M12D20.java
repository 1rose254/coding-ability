package com.logos.leetcode.dayquestion2026.Dec;

public class M12D20 {

    /**
     * 2104. 子数组范围和
     * <a href="https://leetcode.cn/problems/sum-of-subarray-ranges/description/"/>
     */
    class Solution {
        public long subArrayRanges(int[] nums) {
            return sumOfMax(nums) - sumOfMin(nums);
        }

        private long sumOfMin(int[] nums) {
            int n = nums.length;
            long sum = 0;
            int[] stack = new int[n];
            int top = -1;
            for (int i = 0; i <= n; i++) {
                while (top >= 0 && (i == n || nums[stack[top]] >= nums[i])) {
                    int j = stack[top--];
                    int left = top >= 0 ? stack[top] : -1;
                    sum += (long) nums[j] * (j - left) * (i - j);
                }
                if (i < n) {
                    stack[++top] = i;
                }
            }
            return sum;
        }

        private long sumOfMax(int[] nums) {
            int n = nums.length;
            long sum = 0;
            int[] stack = new int[n];
            int top = -1;
            for (int i = 0; i <= n; i++) {
                while (top >= 0 && (i == n || nums[stack[top]] <= nums[i])) {
                    int j = stack[top--];
                    int left = top >= 0 ? stack[top] : -1;
                    sum += (long) nums[j] * (j - left) * (i - j);
                }
                if (i < n) {
                    stack[++top] = i;
                }
            }
            return sum;
        }
    }

}
