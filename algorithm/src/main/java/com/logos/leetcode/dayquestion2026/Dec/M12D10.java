package com.logos.leetcode.dayquestion2026.Dec;

import java.util.HashMap;
import java.util.Map;

public class M12D10 {

    /**
     * 2295. 替换数组中的元素
     * <a href="https://leetcode.cn/problems/replace-elements-in-an-array/description/"/>
     */

    class Solution {
        public int[] arrayChange(int[] nums, int[][] operations) {
            Map<Integer, Integer> pos = HashMap.newHashMap(nums.length);
            for (int i = 0; i < nums.length; i++) {
                pos.put(nums[i], i);
            }

            for (int[] op : operations) {
                int old = op[0];
                int new_ = op[1];
                int i = pos.remove(old);
                nums[i] = new_;
                pos.put(new_, i);
            }
            return nums;
        }
    }

}
