package com.smc.algosandds.interviewproblems.firstnondupechar;

import java.util.HashMap;
import java.util.Map.Entry;

public class FirstNonDuplicateCharacterSolution1 {

	public static void main(String[] args) {
		String tc = "indeed";
		System.out.println("Input: " + tc + "\tAnswer: " + getFirstNonDuplicateChar(tc));
		
		tc = "apple";
		System.out.println("Input: " + tc + "\tAnswer: " + getFirstNonDuplicateChar(tc));
		
		tc = "google";
		System.out.println("Input: " + tc + "\tAnswer: " + getFirstNonDuplicateChar(tc));
		
		tc = "indeedi";
		System.out.println("Input: " + tc + "\tAnswer: " + getFirstNonDuplicateChar(tc));
		
		tc = "llama";
		System.out.println("Input: " + tc + "\tAnswer: " + getFirstNonDuplicateChar(tc));
	}
	
	private static char getFirstNonDuplicateChar(String string) {
		HashMap<Character, DataAboutChar> map = new HashMap<>();
		char[] charArray = string.toCharArray();
		
		for (int i = 0; i < charArray.length; i++) {
			char thisChar = charArray[i];
			
			if (!map.containsKey(thisChar)) {
				DataAboutChar p = new DataAboutChar(i, 1);
				p.count = 1;
				p.firstIndex = i;
				map.put(thisChar,  p);
			} else {
				DataAboutChar position = map.get(thisChar);
				position.count++;
			}
		}
		
		char firstNonDupe = '*';
		int atIndex = Integer.MAX_VALUE;
		
		for (Entry<Character, DataAboutChar> entry :   map.entrySet()) {
			if (entry.getValue().count > 1) {
				continue;
			}
			
			int firstIndex = entry.getValue().firstIndex;
			if (firstIndex < atIndex) {
				firstNonDupe = entry.getKey();
				atIndex = firstIndex;
			}
		}
		
		return firstNonDupe;
	}
	
}

class DataAboutChar {
	public DataAboutChar(int firstIndex, int count) {
		this.firstIndex = firstIndex;
		this.count = count;
	}
	
	int firstIndex;
	int count;
}