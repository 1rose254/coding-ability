package com.logos.leetcode.dayquestion2026.Dec;

public class M12D27 {

    /**
     * 3894. 交通信号灯的颜色
     * <a href="https://leetcode.cn/problems/traffic-signal-color/description/"/>
     */
    class Solution {
        public String trafficSignal(int timer) {
            if (timer == 0) {
                return "Green";
            }
            if (timer == 30) {
                return "Orange";
            }
            if (timer > 30 && timer <= 90) {
                return "Red";
            }
            return "Invalid";
        }
    }

}
