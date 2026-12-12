package com.logos.leetcode.dayquestion2026.Dec;

public class M12D12 {

    /**
     * 3732. 一次替换后的三元素最大乘积
     * <a href="https://leetcode.cn/problems/maximum-product-of-three-elements-after-one-replacement/description/"/>
     */

    class Solution {
        public long maxProduct(int[] nums) {
            int mx = 0;
            int mx2 = 0;
            for (int x : nums) {
                x = Math.abs(x);
                if (x > mx) {
                    mx2 = mx;
                    mx = x;
                } else if (x > mx2) {
                    mx2 = x;
                }
            }
            return 100000L * mx * mx2;
        }
    }

}
