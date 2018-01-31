package com.smc.algosandds.arrays.maximumsumsubarray;

/**
 * https://www.geeksforgeeks.org/largest-sum-contiguous-subarray/
 *
 * @author seshu
 */
public class MaximumSumSubArrayExtn {

    private final int[] array;

    public MaximumSumSubArrayExtn(int[] array) {
        this.array = array;
    }

    private void run() {
        int sofar = this.array[0];
        int sofar_begin = 0;
        int sofar_end = 0;

        int best = this.array[0];
        int best_begin = 0;
        int best_end = 0;

        for (int i = 1; i < this.array.length; i++) {

            sofar = max(this.array[i], sofar + this.array[i]);
            if (this.array[i] > sofar + this.array[i]) {
                sofar_begin = i;
                sofar_end = i;
            } else {
                sofar_end = i;
            }

            if (sofar > best) {
                best_begin = sofar_begin;
                best_end = sofar_end;
            }
            best = max(sofar, best);
        }

        System.out.println("Sum of Maximum Sub Array: " + best);
        System.out.println("\nSequence: ");
        for (int i = best_begin; i <= best_end; i++) {
            System.out.print(this.array[i] + " ");
        }
    }

    private int max(int x, int y) {
        return x > y ? x : y;
    }

    public static void main(String[] args) {
        int[] array = {-2, -3, 4, -1, -2, 1, 5, -3};
        // Sum of Maximum Sub Array: 7
        // Sequence:
        // -3 4 -1 -2 1 5
        MaximumSumSubArrayExtn mssa = new MaximumSumSubArrayExtn(array);

        mssa.run();
    }
}
