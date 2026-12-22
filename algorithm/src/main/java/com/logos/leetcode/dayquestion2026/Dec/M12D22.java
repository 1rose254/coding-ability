package com.logos.leetcode.dayquestion2026.Dec;

import java.util.Arrays;

public class M12D22 {

    /**
     * 3545. 不同字符数量最多为 K 时的最少删除数
     * <a href="https://leetcode.cn/problems/minimum-deletions-for-at-most-k-distinct-characters/description/"/>
     */
    class Solution {
        public int minDeletion(String s, int k) {
            int[] freq = new int[26];
            for (char c : s.toCharArray()) {
                freq[c - 'a']++;
            }
            int[] counts = new int[26];
            int distinct = 0;
            for (int f : freq) {
                if (f > 0) {
                    counts[distinct++] = f;
                }
            }
            if (distinct <= k) {
                return 0;
            }
            Arrays.sort(counts, 0, distinct);
            int ans = 0;
            for (int i = 0; i < distinct - k; i++) {
                ans += counts[i];
            }
            return ans;
        }
    }

}
