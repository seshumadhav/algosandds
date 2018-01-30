package com.smc.algosandds.sortingsandsearchings.sortedsets;

/**
 * @author seshu
 */
public class UnionOfTwoSortedSets {

    public static void main(String[] args) {
        int[] array1 = {10, 20, 30, 40, 50, 60, 70};
        int[] array2 = {1, 2, 3, 4, 7, 8, 9, 10, 14, 16};

        System.out.println(printArray(union(array1, array2)));

        System.out.println("\n6th Smallest: " + getKthSmallestInUnion(array1, array2, 6));
        System.out.println("7th Smallest: " + getKthSmallestInUnion(array1, array2, 7));
        System.out.println("8th Smallest: " + getKthSmallestInUnion(array1, array2, 8));
        System.out.println("9th Smallest: " + getKthSmallestInUnion(array1, array2, 9));
        System.out.println("10th Smallest: " + getKthSmallestInUnion(array1, array2, 10));
    }

    private static int[] union(int[] array1, int[] array2) {
        int i = 0, j = 0, k = 0;
        int[] union = new int[array1.length + array2.length];

        while (i < array1.length && j < array2.length) {
            if (array1[i] == array2[j]) {
                union[k++] = array1[i++];
                union[k++] = array2[j++];
            } else if (array1[i] < array2[j]) {
                union[k++] = array1[i++];
            } else if (array1[i] > array2[j]) {
                union[k++] = array2[j++];
            }
        }

        if (i == array1.length) {
            while (j < array2.length) {
                union[k++] = array2[j++];
            }
        } else { // j == array2.length
            while (i < array1.length) {
                union[k++] = array1[i++];
            }
        }

        return union;
    }

    private static int getKthSmallestInUnion(int[] array1, int[] array2, int k) {
        int i = 0, j = 0;
        int numSmallestNumbersPassed = 0;
        int ithSmallest = Integer.MAX_VALUE;

        while (i < array1.length && j < array2.length && numSmallestNumbersPassed < k) {
            if (array1[i] == array2[j]) {
                ithSmallest = array1[i];
                numSmallestNumbersPassed += 2;
                i++;
                j++;
            } else if (array1[i] < array2[j]) {
                ithSmallest = array1[i++];
                numSmallestNumbersPassed++;
            } else if (array1[i] > array2[j]) {
                ithSmallest = array2[j++];
                numSmallestNumbersPassed++;
            }
        }

        if (numSmallestNumbersPassed >= k) {
            return ithSmallest;
        }

        if (i == array1.length) {
            while (j < array2.length && numSmallestNumbersPassed < k) {
                ithSmallest = array2[j++];
                numSmallestNumbersPassed++;
            }
        } else { // j == array2.length
            while (i < array1.length && numSmallestNumbersPassed < k) {
                ithSmallest = array1[i++];
                numSmallestNumbersPassed++;
            }
        }

        if (numSmallestNumbersPassed >= k) {
            return ithSmallest;
        }

        return Integer.MAX_VALUE; // Could not find
    }

    private static final String printArray(int[] array) {
        StringBuilder sb = new StringBuilder();

        sb.append("[");
        boolean firstItemPassed = false;
        for (int item : array) {
            if (firstItemPassed) {
                sb.append(", ");
            }
            sb.append(item);
            firstItemPassed = true;
        }
        sb.append("]");

        return sb.toString();
    }

}
