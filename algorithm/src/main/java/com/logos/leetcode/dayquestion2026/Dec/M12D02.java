package com.logos.leetcode.dayquestion2026.Dec;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @Package com.logos.leetcode.dayquestion2026.Dec
 * @author logos
 * date 2026/12/2 11:29
 * @version v1.0
 */
public class M12D02 {

    /**
     * 1202. 交换字符串中的元素
     * <a href="https://leetcode.cn/problems/smallest-string-with-swaps/description/"/>
     */

    class Solution {
        public String smallestStringWithSwaps(String S, List<List<Integer>> pairs) {
            char[] s = S.toCharArray();
            int n = s.length;
            int[] fa = new int[n];
            Arrays.setAll(fa, i -> i);

            for (List<Integer> p : pairs) {
                int x = find(p.get(0), fa);
                int y = find(p.get(1), fa);
                fa[x] = y;
            }

            List<Integer>[] idxGroups = new ArrayList[n];
            Arrays.setAll(idxGroups, _ -> new ArrayList<>());
            for (int i = 0; i < n; i++) {
                int rt = find(i, fa);
                idxGroups[rt].add(i);
            }

            for (List<Integer> idx : idxGroups) {
                int m = idx.size();
                char[] t = new char[m];
                for (int i = 0; i < m; i++) {
                    t[i] = s[idx.get(i)];
                }
                Arrays.sort(t);

                for (int i = 0; i < m; i++) {
                    s[idx.get(i)] = t[i];
                }
            }

            return new String(s);
        }

        private int find(int x, int[] fa) {
            if (fa[x] != x) {
                fa[x] = find(fa[x], fa);
            }
            return fa[x];
        }
    }

}
