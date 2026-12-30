package com.logos.leetcode.dayquestion2026.Dec;

import java.util.HashMap;
import java.util.Map;

public class M12D30 {

    /**
     * 2053. 数组中第 K 个独一无二的字符串
     * <a href="https://leetcode.cn/problems/kth-distinct-string-in-an-array/description/"/>
     */
    class Solution {
        public String kthDistinct(String[] arr, int k) {
            Map<String, Integer> count = new HashMap<>();
            for (String s : arr) {
                count.merge(s, 1, Integer::sum);
            }
            for (String s : arr) {
                if (count.get(s) == 1 && --k == 0) {
                    return s;
                }
            }
            return "";
        }
    }

}
