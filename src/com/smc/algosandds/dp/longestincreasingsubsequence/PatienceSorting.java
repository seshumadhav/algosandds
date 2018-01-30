package com.smc.algosandds.dp.longestincreasingsubsequence;

/**
 * @author seshu
 */
public class PatienceSorting {

    private final int[] input;
    private final int[] activeLists;
    private int numActiveLists = 0;

    public PatienceSorting(int[] input) {
        this.input = input;
        this.activeLists = new int[input.length];

        for (int i = 0; i < input.length; i++) {
            this.activeLists[i] = -1;
        }
    }

    private void run() {
        // To handle corner cases
        this.activeLists[0] = this.input[0];
        this.numActiveLists++;

        for (int i = 1; i < this.input.length; i++) {
            int current = this.input[i];

            if (current < this.activeLists[0]) { // Case 1
                this.activeLists[0] = current;
            } else if (current > this.activeLists[this.numActiveLists - 1]) { // Case 2
                this.activeLists[this.numActiveLists++] = current;
            } else { // Case 3
                int j = 0;
                while (j < this.numActiveLists && this.input[j] < current) { // Linear Search; Can use binary search
                    j++;
                }
                this.activeLists[j] = current;
            }
        }

        System.out.println("Length of LIS: " + (this.numActiveLists + 1));
    }

    public static void main(String[] args) {
        // int[] input = {2, 5, 1, 8, 3};
        // int[] input = {2, 4, 3, 5, 1, 7, 6, 9, 8};
        // int[] input = {10, 22, 9, 33, 21, 50, 41, 60};
        // int[] input = {3, 4, -1, 5, 8, 2, 3, 12, 7, 9, 10};
        // int[] input = {0, 8, 4, 12, 2, 10, 6, 14, 1, 9, 5, 13, 3, 11, 7, 15}; // Answer: 6
        int[] input = {2, 5, 3, 7, 11, 8, 10, 13, 6}; // Answer: 6
        PatienceSorting ps = new PatienceSorting(input);
        ps.run();
    }
}
