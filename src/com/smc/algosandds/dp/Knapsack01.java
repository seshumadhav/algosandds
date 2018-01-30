package com.smc.algosandds.dp;

import java.util.function.IntToDoubleFunction;

/**
 * @author seshu
 */
public class Knapsack01 {
    private final int[] weights;
    private final int[] values;
    private final int knapsackCapacity;

    int[][] matrix;
    int numRows;
    int numColumns;

    public Knapsack01(int[] weights, int[] values, int knapsackCapacity) {
        this.weights = weights;
        this.values = values;
        this.knapsackCapacity = knapsackCapacity;

        numRows = knapsackCapacity + 1;
        numColumns = weights.length;

        matrix = new int[numRows][numColumns];
        initRecurrence();
    }

    private void initRecurrence() {
        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < numColumns; j++) {
                matrix[i][j] = -1;
            }
        }
    }

    private int computeRecurrence(int W, int k) {
        System.out.println("computeRecurrence(" + W + ", " + k + ")");

        if (k == 0) {
            matrix[W][k] = 0;
            return matrix[W][k];
        }

        if (matrix[W][k] != -1) {
            return matrix[W][k];
        }

        int valueEarned;
        if (weights[k] > W) {
            valueEarned = computeRecurrence(W, k-1);
        } else {
            valueEarned = max(
                    computeRecurrence(W, k-1),
                    values[k] + computeRecurrence(W-weights[k], k-1)
            );
        }

        matrix[W][k] = valueEarned;
        return valueEarned;
    }

    private int computeBottomup() {
        for (int i = 0; i < numRows; i++) { // Rows are knapsackWeight accumulated so far
            for (int j = 0; j < numColumns; j++) { // Columns are weights
                if (i == 0 || j == 0) {
                    matrix[i][j] = 0;
                 } else {
                    if (weights[j] > i) { // Skip jth weight
                        matrix[i][j] = matrix[i][j-1];
                    } else {
                        int lessWeightAfterAddingWeightJ = i - weights[j];
                        int valueOfWeightJ = values[j];
                        matrix[i][j] = max(matrix[i][j-1], valueOfWeightJ + matrix[lessWeightAfterAddingWeightJ][j-1]);
                    }
                 }
            }
        }

        return matrix[numRows-1][numColumns-1];
    }

    private int max(int x, int y) {
        return x > y ? x : y;
    }

    public static void main(String[] args) {
        int[] weights = {0, 10, 20, 30};
        int[] values = {0, 60, 100, 120};
        int knapsackCapacity = 50;

        Knapsack01 ks = new Knapsack01(weights, values, knapsackCapacity);
        System.out.println("Value Earned (Recurrence): " + ks.computeRecurrence(knapsackCapacity, weights.length-1));
        System.out.println("Value Earned (Bottom Up): " + ks.computeBottomup());
    }
}

