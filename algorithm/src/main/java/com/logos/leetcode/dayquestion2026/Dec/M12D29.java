package com.logos.leetcode.dayquestion2026.Dec;

import java.util.Arrays;

public class M12D29 {

    /**
     * 3530. 有向无环图中合法拓扑排序的最大利润
     * <a href="https://leetcode.cn/problems/maximum-profit-from-valid-topological-order-in-dag/description/"/>
     */
    class Solution {
        public int maxProfit(int n, int[][] edges, int[] score) {
            int[] pre = new int[n];
            for (int[] e : edges) {
                pre[e[1]] |= 1 << e[0];
            }
            int full = (1 << n) - 1;
            int[] dp = new int[full + 1];
            Arrays.fill(dp, -1);
            dp[0] = 0;
            for (int mask = 0; mask <= full; mask++) {
                int cur = dp[mask];
                if (cur < 0) {
                    continue;
                }
                int pos = Integer.bitCount(mask) + 1;
                int rem = full ^ mask;
                while (rem != 0) {
                    int bit = rem & -rem;
                    int v = Integer.numberOfTrailingZeros(bit);
                    if ((pre[v] & mask) == pre[v]) {
                        int next = mask | bit;
                        int val = cur + score[v] * pos;
                        if (val > dp[next]) {
                            dp[next] = val;
                        }
                    }
                    rem -= bit;
                }
            }
            return dp[full];
        }
    }

}
