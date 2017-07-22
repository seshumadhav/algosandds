package com.smc.algosandds.sortingsandsearchings;

/**
 * 
 * @author seshu
 */
public class BubbleSort {
	
	public static void main(String[] args) {
		int[] array = {10, 60, 70, 30, 20, 50, 40};
		System.out.println(printArray(bubbleSort(array)));
	}
	
	private static int[] bubbleSort(int[] array) {
		for(int i = 0; i < array.length; i++) {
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
