package com.logos.leetcode.dayquestion2026.Dec;

public class M12D17 {

    /**
     * 3872. 替换最多一个元素后的最长等差子数组
     * <a href="https://leetcode.cn/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/description/"/>
     */
    class Solution {
        public int longestArithmetic(int[] nums) {
            int[] pre = calc(nums);
            int ans = 0;
            for (int x : pre) {
                ans = Math.max(ans, x);
            }
            ans++;
            int n = nums.length;
            if (ans >= n) {
                return n;
            }
            reverse(nums);
            int[] suf = calc(nums);
            reverse(suf);
            reverse(nums);
            for (int i = 1; i < n - 1; i++) {
                int d2 = nums[i + 1] - nums[i - 1];
                if (d2 % 2 != 0) {
                    continue;
                }
                boolean okLeft = i > 1 && nums[i - 1] - nums[i - 2] == d2 / 2;
                boolean okRight = i + 2 < n && nums[i + 2] - nums[i + 1] == d2 / 2;
                if (okLeft && okRight) {
                    ans = Math.max(ans, pre[i - 1] + 1 + suf[i + 1]);
                } else if (okLeft) {
                    ans = Math.max(ans, pre[i - 1] + 2);
                } else if (okRight) {
                    ans = Math.max(ans, suf[i + 1] + 2);
                }
            }
            return ans;
        }

        private int[] calc(int[] nums) {
            int n = nums.length;
            int[] pre = new int[n];
            pre[0] = 1;
            pre[1] = 2;
            for (int i = 2; i < n; i++) {
                if (nums[i - 2] + nums[i] == nums[i - 1] * 2) {
                    pre[i] = pre[i - 1] + 1;
                } else {
                    pre[i] = 2;
                }
            }
            return pre;
        }

        private void reverse(int[] a) {
            for (int i = 0, j = a.length - 1; i < j; i++, j--) {
                int tmp = a[i];
                a[i] = a[j];
                a[j] = tmp;
            }
        }
    }

}
