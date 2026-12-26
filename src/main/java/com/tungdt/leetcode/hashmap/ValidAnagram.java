package com.tungdt.leetcode.hashmap;

import java.net.InetSocketAddress;
import java.util.HashMap;

public class ValidAnagram {

	public static void main(String[] args) {
		String s = "ABCV";
		String t = "VABC";
		
		System.out.println(isAnagram(s, t));
	}
	
	public static boolean isAnagramNew(String s, String t) {
		if(s.length() != t.length()) return false;
		
		HashMap<Character, Integer> mapS = new HashMap<Character, Integer>();
		HashMap<Character, Integer> mapT = new HashMap<Character, Integer>();
		
		for(int i = 0; i<s.length(); i++ ) {
			if(mapS.get(s.charAt(i)) == null) {
				mapS.put(s.charAt(i), 1);
			}else {
				mapS.put(s.charAt(i), mapS.get(s.charAt(i)) +1);
			}
			
			if(mapT.get(t.charAt(i)) == null) {
				mapT.put(t.charAt(i), 1);
			}else {
				mapT.put(t.charAt(i), mapT.get(t.charAt(i)) +1);
			}
		}
		
		if(mapS.equals(mapT)) {
			return true;
		}
		return false;
    }
	
	public static boolean isAnagram(String s, String t) {
		if(s.length() != t.length()) return false;
		
		int[] arrayNumber = new int[26];
		
		for(int i = 0; i<s.length(); i++) {	
			arrayNumber[s.charAt(i) - 'a']++;
			arrayNumber[t.charAt(i) - 'a']--;
		}
		
		for(int i : arrayNumber) {
			if(i != 0) return false;
		}
		
		return true;
	}
}
