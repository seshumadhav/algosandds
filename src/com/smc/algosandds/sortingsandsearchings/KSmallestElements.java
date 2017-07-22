package com.smc.algosandds.sortingsandsearchings;

import java.util.List;

/**
 * 
 * @author seshu
 */
public class KSmallestElements {
	
	public static void main(String[] args) {
		int[] array = {1, 23, 12, 9, 30, 2, 50};
		System.out.println(printArray(kSmallestUsingBubbleSort(array, 7)));
	}
	
	private static int[] kSmallestUsingBubbleSort(int[] array, int k) {
		int[] onlyLargestKSorted = bubbleSort(array, k);
		int len = array.length;
		int[] kLargest = new int[k];
		for (int i = len - k, j = 0; i < len; i++) {
			kLargest[j++] = array[i];
		}
		return kLargest;
	}
	
	private static int[] bubbleSort(int[] array, int k) {
		for(int i = 0; i < k; i++) {
			for(int j = 0; j < array.length - 1 - i; j++) {
				if (array[j] > array[j+1]) {
					swap(array, j, j+1);
				}
			}
		}
		
		return array;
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
