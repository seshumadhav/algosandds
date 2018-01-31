package com.smc.algosandds.arrays.maximumsumsubarray;

/**
 * https://www.careercup.com/question?id=5180595304923136
 *
 * @author seshu
 */
public class StocksBuyAndSellExtn {
    private final int[] stockPrices;

    public StocksBuyAndSellExtn(int[] stockPrices) {
        this.stockPrices = stockPrices;
    }

    private void run() {
        int profitSofar = 0;
        int sofar_begin = 0;
        int sofar_end = 0;

        int bestProfit = 0;
        int best_begin = 0;
        int best_end = 0;

        for (int i = 1; i < this.stockPrices.length; i++) {
            int profitIfSoldNow = this.stockPrices[i] - this.stockPrices[sofar_begin];

            // If we go into negative by selling now, then sell at previous stock price and start counting again
            if (profitIfSoldNow <= 0) {
                sofar_end = i - 1;

                // Record that you had best profit between sofar_begin an sofar_end
                if (profitSofar > bestProfit) {
                    bestProfit = profitSofar;
                    best_begin = sofar_begin;
                    best_end = sofar_end;
                }

                // Reset for re-computation
                profitSofar = 0;
                sofar_begin = i;
                sofar_end = i;
            } else { // I am not going into losses by selling now
                profitSofar = profitIfSoldNow;
                sofar_end = i;

                // But, if our profit is declining by selling now, update best Profit if needed.
                if (profitSofar > bestProfit) {
                    bestProfit = profitSofar;
                    best_begin = sofar_begin;
                    best_end = sofar_end;
                }
            }
        }

        if (profitSofar > bestProfit) {
            bestProfit = profitSofar;
            best_begin = sofar_begin;
            best_end = sofar_end;
        }

        System.out.println("Max Profit: " + bestProfit);
        System.out.println("Buy at: " + this.stockPrices[best_begin] + "; Sell at " + this.stockPrices[best_end]);
    }

    private int max(int x, int y) {
        return x > y ? x : y;
    }

    public static void main(String[] args) {
        int[] stockPrices = {100, 180, 260, 310, 40, 535, 695};
        //
        // ANSWER:
        // Max Profit: 655
        // Buy at: 40; Sell at 695

        // int[] stockPrices = {10, 30, 42, 15, 20, 50, 10, 25};
        //
        // ANSWER:
        // Max Profit: 40
        // Buy at: 10; Sell at 50

        // int[] stockPrices = {10, 5, 30, 42, 15, 20, 50, 10};
        //
        // ANSWER:
        // Max Profit: 40
        // Buy at: 10; Sell at 50
        StocksBuyAndSellExtn sbas = new StocksBuyAndSellExtn(stockPrices);
        sbas.run();
    }
}