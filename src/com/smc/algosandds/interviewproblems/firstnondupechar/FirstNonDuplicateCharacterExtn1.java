package com.smc.algosandds.interviewproblems.firstnondupechar;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Longest substring of non-dupe characters
 *  
 * @author seshumadhav@gmail.com
 */
public class FirstNonDuplicateCharacterExtn1 {

	public static void main(String[] args) {
		String tc = "indeed";
		System.out.println("Input: " + tc + "\tAnswer: " + getLongestSubstring(tc));
		
		tc = "penguin";
		System.out.println("Input: " + tc + "\tAnswer: " + getLongestSubstring(tc));
		
		tc = "hippopotamus";
		System.out.println("Input: " + tc + "\tAnswer: " + getLongestSubstring(tc));
	}
	
	private static String getLongestSubstring(String string) {
		 final Map<Character, AtomicInteger> map = new HashMap<>();
		  final char[] inputArray = string.toCharArray();
		   
		  for (final char cur: inputArray) {
		    if (!map.containsKey(cur))
		      map.put(cur, new AtomicInteger(0));
		     
		    map.get(cur).getAndIncrement();
		  }
		   
		  return getLongest(inputArray, map);
	}
	
	private static String getLongest(char[] charArray, Map<Character, AtomicInteger> map) {
		String longest = "";
		
		int i = 0;
		while (i < charArray.length) {
			if (map.get(charArray[i]).get() == 1) {
				String thisSubstring  = "" + charArray[i];
				int j = i + 1;
				while (j < charArray.length && map.get(charArray[j]).get() == 1) {
					thisSubstring += charArray[j];
					j++;
				}
				
				if (thisSubstring.length() > longest.length()) {
					longest = thisSubstring;
				}
				i = j;
			} else {
				i++;
			}
		}
		
		return longest;
	}
	
}
