package com.smc.algosandds.sortingsandsearchings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author seshu
 */
public class PairForSuperNumber {

    public static Map<Integer, List<Integer>> makeMap(int[] array, int sum) {
        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < array.length; i++) {
            int number = array[i];

            if (!map.containsKey(number)) {
                map.put(number, new ArrayList<Integer>());
            }
            map.get(number).add(i);
        }

        return map;
    }

    public static void findPair(int[] array, int sum) {
        Map<Integer, List<Integer>> numberMap = makeMap(array, sum);

        for (int i = 0; i < array.length; i++) {
            int number = array[i];
            int numberNeededToFormPair = sum - number;

            if (numberMap.get(number).isEmpty()) {
                continue;
            }

            numberMap.get(number).remove(0); // Prep step to avoid using same number
            if (numberMap.containsKey(numberNeededToFormPair) && !numberMap.get(numberNeededToFormPair).isEmpty()) {
                numberMap.get(numberNeededToFormPair).remove(0);
                System.out.println("Pair found - (" + number + ", " + numberNeededToFormPair + ")");
            } else {
                numberMap.get(number).add(0, i); // Rollback prep step when not needed
            }
        }
    }

    public static void main(String[] args) {
        int[] input =
//                {1, 4, 45, 6, 10, 8}
//                {1, 4, 45, 6, 10, -8, 5, 5}
        {9, 7, 45, 6, 10, 8}
                ;
        int sum =
//                16
//                10
                16
                ;

        findPair(input, sum);
    }
}
