package com.logos.leetcode.dayquestion2026.Dec;

public class M12D31 {

    /**
     * 1791. 找出星型图的中心节点
     * <a href="https://leetcode.cn/problems/find-center-of-star-graph/description/"/>
     */
    class Solution {
        public int findCenter(int[][] edges) {
            int a = edges[0][0];
            int b = edges[0][1];
            return a == edges[1][0] || a == edges[1][1] ? a : b;
        }
    }

}
