package com.logos.leetcode.dayquestion2026.Dec;

public class M12D25 {

    /**
     * 672. 灯泡开关 Ⅱ
     * <a href="https://leetcode.cn/problems/bulb-switcher-ii/description/"/>
     */
    class Solution {
        public int flipLights(int n, int presses) {
            if (presses == 0) {
                return 1;
            }
            if (n == 1) {
                return 2;
            }
            if (n == 2) {
                return presses == 1 ? 3 : 4;
            }
            if (presses == 1) {
                return 4;
            }
            if (presses == 2) {
                return 7;
            }
            return 8;
        }
    }

}
