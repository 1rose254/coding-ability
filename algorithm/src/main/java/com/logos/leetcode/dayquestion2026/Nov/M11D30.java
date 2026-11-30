package com.logos.leetcode.dayquestion2026.Nov;

import java.util.HashMap;
import java.util.Map;

/**
 * @Package com.logos.leetcode.dayquestion2026.Nov
 * @author logos
 * date 2026/11/30 10:45
 * @version v1.0
 */
public class M11D30 {

    /**
     * 1357. 每隔 n 个顾客打折
     * <a href="https://leetcode.cn/problems/apply-discount-every-n-orders/description/"/>
     */

    class Cashier {
        private final Map<Integer, Integer> productToPrice = new HashMap<>();
        private final int n;
        private final double discount;
        private int customers = 0;

        public Cashier(int n, int discount, int[] products, int[] prices) {
            for (int i = 0; i < products.length; i++) {
                productToPrice.put(products[i], prices[i]);
            }
            this.n = n;
            this.discount = 1 - discount / 100.0;
        }

        public double getBill(int[] product, int[] amount) {
            double bill = 0;
            for (int i = 0; i < product.length; i++) {
                bill += productToPrice.get(product[i]) * amount[i];
            }

            customers++;
            if (customers % n == 0) {
                bill *= discount;
            }

            return bill;
        }
    }

}
