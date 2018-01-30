package com.smc.algosandds.sortingsandsearchings.sortedsets;

/**
 * @author seshu
 */
public class MedianOfTwoSortedSets {

    public static void main(String[] args) {
        int[] array1 = {1, 12, 15, 26, 38};
        int[] array2 = {2, 13, 17, 30, 45};

        System.out.println("Array 1: \t" + printArray(array1));
        System.out.println("Array 2: \t" + printArray(array2));
        System.out.println("Union: \t\t" + printArray(union(array1, array2)));
        System.out.println("Median(Naive): \t" + medianWhenEqualSizeArraysNaive(array1, array2));
        System.out.println("Median(SmartNaive): \t" + medianWhenEqualSizeArraysSmartNaive(array1, array2));
        System.out.println("Median(FromMedians): \t" + medianWhenEqualSizeArraysFromMedians(array1, array2));
        System.out.println("\n\n-----\n\n");

        array1 = new int[]{1, 2, 3, 6};
        array2 = new int[]{4, 6, 8, 10};

        System.out.println("Array 1: \t" + printArray(array1));
        System.out.println("Array 2: \t" + printArray(array2));
        System.out.println("Union: \t\t" + printArray(union(array1, array2)));
        System.out.println("Median(Naive): \t" + medianWhenEqualSizeArraysNaive(array1, array2));
        System.out.println("Median(SmartNaive): \t" + medianWhenEqualSizeArraysSmartNaive(array1, array2));
        System.out.println("Median(FromMedians): \t" + medianWhenEqualSizeArraysFromMedians(array1, array2));
        System.out.println("\n\n-----\n\n");


        array1 = new int[]{10, 20, 30, 40};
        array2 = new int[]{5, 9, 11, 15};

        System.out.println("Array 1: \t" + printArray(array1));
        System.out.println("Array 2: \t" + printArray(array2));
        System.out.println("Union: \t\t" + printArray(union(array1, array2)));
        System.out.println("Median(Naive): \t" + medianWhenEqualSizeArraysNaive(array1, array2));
        System.out.println("Median(SmartNaive): \t" + medianWhenEqualSizeArraysSmartNaive(array1, array2));
        System.out.println("Median(FromMedians): \t" + medianWhenEqualSizeArraysFromMedians(array1, array2));
        System.out.println("\n\n-----\n\n");
    }

    private static int medianWhenEqualSizeArraysNaive(int[] array1, int[] array2) {
        int i = 0, j = 0, k = 0;
        int indexWhereMedianLargeIsPresent = (array1.length + array2.length) / 2;
        int medianSmall = Integer.MAX_VALUE, medianBig = Integer.MAX_VALUE;
        int median = -1;

        while (i < array1.length && j < array2.length && k <= indexWhereMedianLargeIsPresent) {
            if (array1[i] == array2[i]) {
                medianBig = array1[i];
                medianSmall = medianBig;

                i++;
                j++;
                k += 2;
            } else if (array1[i] < array2[j]) {
                medianSmall = medianBig;
                medianBig = array1[i];

                i++;
                k++;
            } else {
                medianSmall = medianBig;
                medianBig = array2[j];

                j++;
                k++;
            }
        }

        if (k > indexWhereMedianLargeIsPresent) {
            median = (medianBig + medianSmall) / 2;
            return median;
        }

        if (i == array1.length) { // array1 exhausted!
            while (j < array2.length && k <= indexWhereMedianLargeIsPresent) {
                medianSmall = medianBig;
                medianBig = array2[j];

                j++;
                k++;
            }

            if (j == array2.length) {
                System.out.println("This case can never happen!");
            }

            median = (medianSmall + medianBig) / 2;
        } else { // array2 exhausted
            while (i < array1.length && k <= indexWhereMedianLargeIsPresent) {
                medianSmall = medianBig;
                medianBig = array1[i];

                i++;
                k++;
            }

            if (i == array1.length) {
                System.out.println("This case can never happen!");
            }

            median = (medianSmall + medianBig) / 2;
        }

        return median;
    }

    /**
     * If you have reached end of the array when finding median of two equal sized arrays,
     * => you have exhausted half of the union set
     * => you should have reached the median now. Stop parsing!
     */
    private static int medianWhenEqualSizeArraysSmartNaive(int[] array1, int[] array2) {
        int i = 0, j = 0;
        int indexWhereMedianLargeIsPresent = (array1.length + array2.length) / 2;
        int medianSmall = Integer.MAX_VALUE, medianBig = Integer.MAX_VALUE;
        int median = -1;

        for (int k = 0; k <= indexWhereMedianLargeIsPresent; k++) {
            if (i == array1.length) {
                medianSmall = array1[i - 1];
                medianBig = array2[0];
                break;
            } else if (j == array2.length) {
                medianSmall = array2[j - 1];
                medianBig = array1[0];
                break;
            } else {
                if (array1[i] < array2[j]) {
                    medianSmall = medianBig;
                    medianBig = array1[i];
                    i++;
                } else if (array1[i] > array2[j]) {
                    medianSmall = medianBig;
                    medianBig = array2[j];
                    j++;
                } else { // Both are same
                    medianSmall = medianBig;
                    medianBig = array1[i];
                    i++;
                    j++;
                    k++;
                }
            }
        }

        median = (medianSmall + medianBig) / 2;
        return median;
    }

    private static int medianWhenEqualSizeArraysFromMedians(int[] array1, int[] array2) {
        return medianWhenEqualSizeArraysFromMediansDelegate(array1, 0, array1.length-1, array2, 0,  array2.length-1);
    }

    private static int medianWhenEqualSizeArraysFromMediansDelegate(int[] array1, int array1Min, int array1Max, int[] array2, int array2Min, int array2Max) {
        int median = -1;

        int array1Size = array1Max - array1Min;
        int array2Size = array2Max - array2Min;
        if (array1Size <= 1 && array2Size <= 1) { // arrays have become size of 2
            int maxOf0s = max(array1[array1Min], array2[array2Min]);
            int minOf1s = min(array2[array1Max], array2[array2Max]);
            median = (maxOf0s + minOf1s) / 2;
            return median;
        }

        int med1 = median(array1, array1Min, array1Max);
        int med2 = median(array2, array2Min, array2Max);

        if (med1 > med2) {
            int newArray1Min = array1Min;
            int newArray1Max = mid(array1Min, array1Max) - 1;

            int newArray2Min = mid(array2Min, array2Max);
            int newArray2Max = array2Max;

            return medianWhenEqualSizeArraysFromMediansDelegate(array1, newArray1Min, newArray1Max, array2, newArray2Min, newArray2Max);
        } else if (med1 < med2) {
            int newArray1Min = mid(array1Min, array1Max);
            int newArray1Max = array1Max;

            int newArray2Min = array2Min;
            int newArray2Max = mid(array2Min, array2Max) - 1;

            return medianWhenEqualSizeArraysFromMediansDelegate(array1, newArray1Min, newArray1Max, array2, newArray2Min, newArray2Max);
        } else { // Both are same
            return med1;
        }
    }

    private static int mid(int begin, int end) {
        return begin + (end-begin)/2;
    }

    private static int median(int[] array, int begin, int end) {
        int length = (end - begin + 1);
        int mid = begin + (length / 2);

        if (length % 2 == 1) {
            return array[mid];
        } else {
            return (array[mid-1] + array[mid])/2;
        }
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

    private static int max(int a, int b) {
        return a > b ? a : b;
    }

    private static int min(int a, int b) {
        return a < b ? a : b;
    }
}
