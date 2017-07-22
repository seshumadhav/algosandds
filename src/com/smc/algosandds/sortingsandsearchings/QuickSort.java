package com.smc.algosandds.sortingsandsearchings;

/**
 * 
 * @author seshu
 */
public class QuickSort {

	public static void main(String[] args) {
		int[] array = {10, 60, 70, 30, 20, 50, 40};
		System.out.println(printArray(quickSort(array)));
	}

	private static int[] quickSort(int[] array) {
		if (array.length == 0 || array.length == 1) {
			return array;
		}
		
		return quickSortDelegate(array, 0, array.length - 1);
	}
	
	private static int[] quickSortDelegate(int[] array, int begin, int end) {
		if (begin > end || begin == end) {
			return array;
		}
		
		if (begin + 1 == end) {
			if (array[begin] > array[end]) {
				swap(array, begin, end);
			}
			
			return array;
		}
		
		int k = partition(array, begin, end); // kth element in array is in right place
		quickSortDelegate(array, begin, k-1);
		quickSortDelegate(array, k+1, end);
		return array;
	}
	
	private static int partition(int[] array, int begin, int end) {
		if (begin == end) {
			return begin;
		}
		
		int pivot = array[begin];
		int i = begin + 1;
		int j = end;
		while (i <= j) {
			while (pivot > array[i]) {i++;}
			while (pivot < array[j]) {j--;}
			if (i < j) {swap(array, i, j);};
		}
		swap(array, begin, j);
		return j;
	}
	
	private static void swap(int[] array, int i, int j) {
		int temp = array[i];
		array[i] = array[j];
		array[j] = temp;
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
