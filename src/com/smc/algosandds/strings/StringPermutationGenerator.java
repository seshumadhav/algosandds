package com.smc.algosandds.strings;

import java.util.HashMap;
import java.util.Map;

/**
 * @author seshu
 */
public class StringPermutationGenerator {

    private static int permutationNumber = 0;

    public static void gen(char input[], int counts[], int depth, char[] result) {
        if (depth == result.length) {
            printArray(result);
            return;
        }

        for (int i = 0; i < counts.length; i++) {
            if (counts[i] == 0) {
                continue;
            }

            counts[i]--;
            result[depth] = input[i];
            gen(input, counts, depth + 1, result);
            counts[i]++;
        }
    }


    private static void printArray(char[] result) {
        System.out.print((permutationNumber + 1) + ". ");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i]);
        }
        System.out.println("");
        permutationNumber++;
    }

    public static void main(String[] args) {
        char[] input = {'A', 'A', 'B', 'C'};

        Map<Character, Integer> counts = new HashMap<>();
        for (char ch : input) {
            if (!counts.containsKey(ch)) {
                counts.put(ch, 0);
            }

            counts.put(ch, counts.get(ch) + 1);
        }

        char[] inputP = new char[counts.size()];
        int[] count = new int[counts.size()];

        int index = 0;
        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            inputP[index] = entry.getKey();
            count[index] = entry.getValue();
            index++;
        }

        for (int i = 0; i < inputP.length; i++) {
            System.out.println("Count(" + inputP[i] + "): " + count[i]);
        }
        System.out.println("");

        char[] result = new char[input.length];
        gen(inputP, count, 0, result);
    }
}
