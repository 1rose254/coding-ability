package com.logos.leetcode.dayquestion2026.Dec;

public class M12D28 {

    /**
     * 3964. 照亮道路的最少灯泡数
     * <a href="https://leetcode.cn/problems/minimum-lights-to-illuminate-a-road/description/"/>
     */
    class Solution {
        public int minLights(int[] lights) {
            int n = lights.length;
            int[] diff = new int[n + 1];
            for (int i = 0; i < n; i++) {
                int v = lights[i];
                if (v > 0) {
                    int l = Math.max(0, i - v);
                    int r = Math.min(n - 1, i + v);
                    diff[l]++;
                    diff[r + 1]--;
                }
            }
            boolean[] covered = new boolean[n];
            int active = 0;
            for (int i = 0; i < n; i++) {
                active += diff[i];
                covered[i] = active > 0;
            }
            int ans = 0;
            for (int i = 0; i < n; i++) {
                if (!covered[i]) {
                    ans++;
                    int j = Math.min(n - 1, i + 1);
                    for (int p = Math.max(0, j - 1); p <= Math.min(n - 1, j + 1); p++) {
                        covered[p] = true;
                    }
                }
            }
            return ans;
        }
    }

}
