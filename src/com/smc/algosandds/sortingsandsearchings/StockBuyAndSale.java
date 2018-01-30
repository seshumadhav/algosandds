package com.smc.algosandds.sortingsandsearchings;

/**
 * @author seshu
 */
public class StockBuyAndSale {

    public static void maxProfit(int[] a) {
        int n = a.length;
        int historicalBestProfit = 0, profitSoFar = 0;
        int bestBuyAt = 0, bestSellAt = 0;
        int thisBuyAt = 0;

        for (int i = 1; i <= n - 1; i++) {
            int thisTransaction = a[i] - a[i - 1];

            if (profitSoFar + thisTransaction < 0) {
                if (profitSoFar > historicalBestProfit) {
                    bestBuyAt = thisBuyAt;
                    bestSellAt = i - 1;
                    historicalBestProfit = profitSoFar;
                }
                profitSoFar = 0;
                thisBuyAt = i;
                continue;
            }

            if (profitSoFar + thisTransaction < profitSoFar) {
                if (profitSoFar > historicalBestProfit) {
                    bestBuyAt = thisBuyAt;
                    bestSellAt = i - 1;
                    historicalBestProfit = profitSoFar;
                }
            }

            profitSoFar += thisTransaction;
        }

        if (profitSoFar > historicalBestProfit) {
            bestBuyAt = thisBuyAt;
            bestSellAt = n - 1;
            historicalBestProfit = profitSoFar;
        }

        System.out.println("Buy at '" + a[bestBuyAt] + "' and sell at '" + a[bestSellAt] + "', to get profit: " + historicalBestProfit);
    }

    public static void maxProfitv2(int[] a) {
        int seen = 0, now = 0;

        for (int i = 0; i < a.length; i++) {
            now = max(a[i] + now, a[i]);
            seen = max(now, seen);
        }

        seen = max(now, seen); // If by the end of array parsing, now was greater than seen
        System.out.println("Profit (as per straight Kadane): " + seen);
    }

    private static int max(int n1, int n2) {
        return n1 > n2 ? n1 : n2;
    }

    public static void main(String[] args) {
        int[] prices =
                {200, 500, 1000, 700, 30, 400, 900, 400, 50}
//                {-2, 1, -3, 4, -1, 2, 1, -5, 4}
//                {100, 180, 260, 310, 40, 535, 695}
                ;
        maxProfit(prices);
        maxProfitv2(getDeltas(prices));
    }

    public static int[] getDeltas(int[] a) {
        int[] deltas = new int[a.length];

        for (int i = 1; i < a.length; i++) {
            deltas[i] = a[i] - a[i - 1];
        }

        return deltas;
    }
}
