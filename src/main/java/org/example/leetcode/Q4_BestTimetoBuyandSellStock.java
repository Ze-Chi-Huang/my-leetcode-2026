package org.example.leetcode;

//You are given an array prices where prices[i] is the price of a given stock on the ith day.
//You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock.
//Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.
public class Q4_BestTimetoBuyandSellStock {

    public static void main(String[] args) {
        int[] prices = {3, 7, 1, 5, 3, 6, 4};
        System.out.println(maxProfit(prices)); // expected: 5
    }

    public static int maxProfit(int[] prices) {
        if (prices == null || prices.length == 0) return 0;
        // 思考: 買賣股票，只存最大值
        int buyPrice = prices[0];
        int max = 0;
        for (int i = 1; i < prices.length; i++) {
            // 嘗試更新歷史最低買入價
            buyPrice = Math.min(buyPrice, prices[i]); //「今天買、今天賣」的利潤一定是 0，不會干擾到最大利潤的紀錄。
            // 嘗試更新最大利潤
            max = Math.max(max, prices[i] - buyPrice);
        }
//        for (int i = 1; i < prices.length; i++) {
//            int currentPrice = prices[i];
        // 計算過去的最低價對今天的影響
//            int profit = currentPrice - buyPrice;
//            if (profit > max) {
//                max = profit;
//            }
//            if (currentPrice < buyPrice) {
//                buyPrice = currentPrice;
//            }
//        }
        return max;
    }
}
