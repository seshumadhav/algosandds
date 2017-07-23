package com.smc.algosandds.interviewproblems.firstnondupechar;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class FirstNonDuplicateCharacterSolution2 {

	public static void main(String[] args) {
		String tc = "indeed";
		System.out.println("Input: " + tc + "\tAnswer: " + getFirstNonDuplicateChar(tc));
		
		tc = "apple";
		System.out.println("Input: " + tc + "\tAnswer: " + getFirstNonDuplicateChar(tc));
		
		tc = "google";
		System.out.println("Input: " + tc + "\tAnswer: " + getFirstNonDuplicateChar(tc));
		
		tc = "indeedi";
		System.out.println("Input: " + tc + "\tAnswer: " + getFirstNonDuplicateChar(tc));
	}
	
	private static Character getFirstNonDuplicateChar(String string) {
		 final Map<Character, AtomicInteger> map = new HashMap<>();
		  final char[] inputArray = string.toCharArray();
		   
		  for (final char cur: inputArray) {
		    if (!map.containsKey(cur))
		      map.put(cur, new AtomicInteger(0));
		     
		    map.get(cur).getAndIncrement();
		  }
		   
		  for (final char cur: inputArray) {
		    if (map.get(cur).get() == 1) {
		      return cur;
		    }
		  }
		   
		  return null;
	}
	
}
