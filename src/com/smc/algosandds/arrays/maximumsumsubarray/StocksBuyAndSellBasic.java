package com.smc.algosandds.arrays.maximumsumsubarray;

/**
 * https://www.careercup.com/question?id=5180595304923136
 *
 * @author seshu
 */
public class StocksBuyAndSellBasic {
    
    private final int[] transactions;

    public StocksBuyAndSellBasic(int[] transactions) {
        this.transactions = transactions;
    }

    private void run() {
        int sofar = this.transactions[0];
        int best = this.transactions[0];

        for (int i = 1; i < this.transactions.length; i++) {
            sofar = max(this.transactions[i], sofar + this.transactions[i]);
            best = max(sofar, best);
        }

        System.out.println("Max Profit: " + best);
    }


    public static void main(String[] args) {
        // int[] stockPrices = {100, 180, 260, 310, 40, 535, 695};
        //
        // ANSWER:
        // Max Profit: 655
        // Buy at: 40; Sell at 695

        // int[] stockPrices = {10, 30, 42, 15, 20, 50, 10, 25};
        //
        // ANSWER:
        // Max Profit: 40
        // Buy at: 10; Sell at 50

        int[] stockPrices = {10, 5, 30, 42, 15, 20, 50, 10};
        //
        // ANSWER:
        // Max Profit: 45
        // Buy at: 5; Sell at 50

        int[] stockPrices2 = getTransactions(stockPrices);
        StocksBuyAndSellBasic sbas = new StocksBuyAndSellBasic(stockPrices2);
        sbas.run();
    }

    private int max(int x, int y) {
        return x > y ? x : y;
    }

    private static int[] getTransactions(int[] stockPrices) {
        int[] transactions = new int[stockPrices.length];
        transactions[0] = 0;
        for (int i = 1; i < stockPrices.length; i++) {
            transactions[i] = stockPrices[i] - stockPrices[i - 1];
        }

        return transactions;
    }
}