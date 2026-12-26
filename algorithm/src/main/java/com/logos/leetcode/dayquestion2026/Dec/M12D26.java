package com.logos.leetcode.dayquestion2026.Dec;

import java.util.ArrayList;
import java.util.List;

public class M12D26 {

    /**
     * 3842. 切换打开灯泡
     * <a href="https://leetcode.cn/problems/toggle-light-bulbs/description/"/>
     */
    class Solution {
        public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
            boolean[] on = new boolean[101];
            for (int b : bulbs) {
                on[b] = !on[b];
            }
            List<Integer> ans = new ArrayList<>();
            for (int i = 1; i <= 100; i++) {
                if (on[i]) {
                    ans.add(i);
                }
            }
            return ans;
        }
    }

}
