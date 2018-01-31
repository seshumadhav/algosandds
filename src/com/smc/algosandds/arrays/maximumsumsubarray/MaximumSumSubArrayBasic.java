package com.smc.algosandds.arrays.maximumsumsubarray;

/**
 * https://www.geeksforgeeks.org/largest-sum-contiguous-subarray/
 *
 * @author seshu
 */
public class MaximumSumSubArrayBasic {

    private final int[] array;

    public MaximumSumSubArrayBasic(int[] array) {
        this.array = array;
    }

    private void run() {
        int sofar = this.array[0];
        int best = this.array[0];

        for (int i = 1; i < this.array.length; i++) {
            sofar = max(this.array[i], sofar + this.array[i]);
            best = max(sofar, best);
        }

        System.out.println("Sum of maximum Sub Array: " + best);
    }

    private int max(int x, int y) {
        return x > y ? x : y;
    }

    public static void main(String[] args) {
        int[] array = {-2, -3, 4, -1, -2, 1, 5, -3};
        MaximumSumSubArrayBasic mssa = new MaximumSumSubArrayBasic(array);

        mssa.run();
    }
}
