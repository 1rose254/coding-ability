package com.logos.leetcode.dayquestion2026.Nov;

import java.util.Arrays;

/**
 * @Package com.logos.leetcode.dayquestion2026.Nov
 * @author logos
 * date 2026/11/29 10:45
 * @version v1.0
 */
public class M11D29 {

    /**
     * 2076. 处理含限制条件的好友请求
     * <a href="https://leetcode.cn/problems/process-restricted-friend-requests/description/"/>
     */

    class Solution {
        public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
            int[] fa = new int[n];
            Arrays.setAll(fa, i -> i);
            boolean[] ans = new boolean[requests.length];
            next:
            for (int i = 0; i < requests.length; i++) {
                int u = find(requests[i][0], fa);
                int v = find(requests[i][1], fa);
                boolean ok = true;
                for (int[] r : restrictions) {
                    int x = find(r[0], fa);
                    int y = find(r[1], fa);
                    if (x == u && y == v || x == v && y == u) {
                        ok = false;
                        continue next;
                    }
                }
                fa[u] = v;
                ans[i] = true;
            }
            return ans;
        }

        private int find(int x, int[] fa) {
            if (fa[x] != x) {
                fa[x] = find(fa[x], fa);
            }
            return fa[x];
        }
    }

}
