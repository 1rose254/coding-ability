package com.logos.leetcode.dayquestion2027.Jan;

public class M01D01 {

    /**
     * 278. 第一个错误的版本
     * <a href="https://leetcode.cn/problems/first-bad-version/description/"/>
     */
    class Solution extends VersionControl {
        public int firstBadVersion(int n) {
            int left = 1;
            int right = n;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (isBadVersion(mid)) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            return left;
        }
    }

    // LeetCode 平台提供 VersionControl.isBadVersion，这里提供本地桩以便编译
    class VersionControl {
        boolean isBadVersion(int version) {
            return false;
        }
    }

}
