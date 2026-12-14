package com.logos.leetcode.dayquestion2026.Dec;

public class M12D14 {

    /**
     * 2088. 统计农场中肥沃金字塔的数目
     * <a href="https://leetcode.cn/problems/count-fertile-pyramids-in-a-land/description/"/>
     */

    class Solution {
        public int countPyramids(int[][] grid) {
            int ans = solve(grid);
            reverse(grid);
            ans += solve(grid);
            return ans;
        }

        private int solve(int[][] grid) {
            int m = grid.length;
            int n = grid[0].length;
            int[][] memo = new int[m][n];
            int ans = 0;
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    ans += Math.max(dfs(i, j, grid, memo) - 1, 0);
                }
            }
            return ans;
        }

        private int dfs(int i, int j, int[][] grid, int[][] memo) {
            if (i == grid.length || j < 0 || j == grid[i].length || grid[i][j] == 0) {
                return 0;
            }
            if (memo[i][j] > 0) {
                return memo[i][j];
            }
            int res1 = dfs(i + 1, j - 1, grid, memo);
            int res2 = dfs(i + 1, j, grid, memo);
            int res3 = dfs(i + 1, j + 1, grid, memo);
            return memo[i][j] = Math.min(Math.min(res1, res2), res3) + 1;
        }

        private void reverse(int[][] a) {
            for (int i = 0, j = a.length - 1; i < j; i++, j--) {
                int[] tmp = a[i];
                a[i] = a[j];
                a[j] = tmp;
            }
        }
    }

}
