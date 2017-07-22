package com.smc.algosandds.sortingsandsearchings;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 *
 * @author seshu
 */
public class HeapSort {

	public static void main(String[] args) {
		int[] array1 = {30, 20, 70, 10, 60, 50, 40};
		System.out.println("MinHeap Naive: " + printArray(heapSortMinHeapNaive(array1)));
		System.out.println("MaxHeap: " + printArray(heapSortMaxHeap(array1)));
		
		int[] array2 = {16, 14, 10, 8, 7, 9, 3, 2, 4, 1};
		System.out.println("MinHeap Naive: " + printArray(heapSortMinHeapNaive(array2)));
		System.out.println("MaxHeap: " + printArray(heapSortMaxHeap(array2)));
	}

	/**
	 * TC: O(NlgN)
	 * 
	 * T(N) = buildMaxHeap + forEveryElement.maxHeapify
	 * 		= O(N) + N.O(lgN)
	 * 		= O(NlgN)
	 */
	private static int[] heapSortMaxHeap(int[] array) {
		buildMaxHeap(array);
		
		for (int heapSize = array.length; heapSize >= 2; heapSize--) {
			int lastIndex = heapSize - 1;
			swap(array, 0, lastIndex);
			maxHeapify(array, 0, heapSize - 1);
		}
		
		return array;
	}
	
	/**
	 * maxHeapify() expects both left and right sub-trees of root are already heapified. 
	 * We can leverage the fact that all the elements in array after index 'n/2' are 
	 * just one level above the leaf level. Which means they have 0 - 2 children.
	 * 
	 * Once a heap is built, you need not rebuild it again from the ground.
	 * 
	 * TC: O(N) 
	 * 
	 * It appears that buildMaxHeap() should take O(NlgN). But that is a simple upper bound. 
	 * A more accurate tighter bound is O(N)
	 */
	private static void buildMaxHeap(int[] array) {
		for (int i = array.length/2; i >= 0; i--) {
			maxHeapify(array, i, array.length);
		}
	}
	
	/**
	 * maxHeapify() expects both left and right sub-trees of root are already heapified.
	 * 
	 * TC: O(lgn)
	 */
	private static void maxHeapify(int[] array, int root, int heapSize) {
		int left = left(root);
		int right = right(root);
		
		int largest = max(array, heapSize-1, root, left, right);
		if (largest != root) {
			swap(array, largest, root);
			maxHeapify(array, largest, heapSize);
		}	
	}
	
	private static int[] heapSortMinHeapNaive(int[] array) {
		int arrayEnd = array.length - 1;
		for (int i = 0; i <= arrayEnd; i++) {
			int last = arrayEnd - i;
			// System.out.println("Heapify: " + printArray(array, 0, arrayEnd - i));
			minHeapifyNaive(array, 0, last);
	
			// System.out.println("\nSmallest Found: " + array[0]);
			swap(array, 0, last);
		}
		
		for (int i = 0, j = arrayEnd; i <= j; i++, j--) {
			swap(array, i, j);
		}
		
		return array;
	}

	/* Min Heap (Naive) */
	private static void minHeapifyNaive(int[] array, int arrayBegin, int arrayEnd) {
		int root = arrayBegin;
		int size = arrayEnd - arrayBegin;
		
		if (!inBounds(root, arrayBegin, arrayEnd) || size <= 1) {
			return;
		}
		
		int left = left(root);
		int right = right(root);
		boolean leftInBounds = inBounds(left, arrayBegin, arrayEnd);
		boolean rightInBounds = inBounds(right, arrayBegin, arrayEnd);
		
		if (leftInBounds && rightInBounds) {
			minHeapifyNaive(array, left, arrayEnd);
			minHeapifyNaive(array, right, arrayEnd);
			int smallerIndex = array[left] < array[right] ? left : right;
			swapIfSmaller(array, smallerIndex, root);
		} else if (leftInBounds) {
			minHeapifyNaive(array, left, arrayEnd);
			swapIfSmaller(array, left, root);
		} else if (rightInBounds){ // rightInBounds
			minHeapifyNaive(array, right, arrayEnd);
			swapIfSmaller(array, right, root);
		}
	}
	
	private static void swapIfSmaller(int[] array, int index1, int index2) {
		if (array[index1] < array[index2]) {
			swap(array, index1, index2);
		}
	}
	
	private static boolean inBounds(int index, int min, int max) {
		return index >= min && index <= max;
	}
	
	private static boolean inBounds(int length, int index) {
		return index >= 0 && index < length;
	}
	
	private static int left(int index) {
		return index * 2 + 1;
	}
	
	private static int right(int index) {
		return index * 2 + 2;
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
	
	private static final String printArray(int[] array, int begin, int end) {
		StringBuilder sb = new StringBuilder();

		sb.append("[");
		boolean firstItemPassed = false;
		for (int i = begin; i <= end; i++) {
			int item = array[i];
			if (firstItemPassed) {
				sb.append(", ");
			}
			sb.append(item);
			firstItemPassed = true;
		}
		sb.append("]");

		return sb.toString();
	}
	
	private static int max(int[] array, int permittedLastPos, int pos1, int pos2, int pos3) {
		List<Integer> validIndices = new ArrayList<>();
		
		if (pos1 >=0 && pos1 <= permittedLastPos) {
			validIndices.add(pos1);
		}
		
		if (pos2 >=0 && pos2 <= permittedLastPos) {
			validIndices.add(pos2);
		}
		
		if (pos3 >=0 && pos3 <= permittedLastPos) {
			validIndices.add(pos3);
		}
		
		int maxI = validIndices.get(0);
		for (int index : validIndices) {
			if (array[index] > array[maxI]) {
				maxI = index;
			}
		}
		
		return maxI;
	}

}
