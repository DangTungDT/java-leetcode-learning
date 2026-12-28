package com.tungdt.leetcode.hashmap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class GroupAnagrams {
	public static void main(String[] args) {
		String[] arrString = { "act", "pots", "tops", "cat", "stop", "hat" };
		List<List<String>> list = groupAnagrams(arrString);

		for (List<String> i : list) {

			for (String item : i) {
				System.out.print(item + "\t");
			}
			System.out.println();
		}
	}

	public static List<List<String>> groupAnagrams(String[] strs) {

//		HashMap<String, List<String>> map = new HashMap<>();
//		for (int i = 0; i < strs.length; i++) {
//			char[] arrChar = strs[i].toCharArray();
//			int[] alphabeNum = new int[26];
//			for (char itemNumber : arrChar) {
//				alphabeNum[itemNumber - 'a']++;
//			}
//			String key = Arrays.toString(alphabeNum);
//
//			if (!map.containsKey(key)) {
//				map.put(key, new ArrayList<String>());
//			}
//			map.get(key).add(strs[i]);
//		}
//
//		List<List<String>> result = new ArrayList<List<String>>(map.values());
//		return result;
		HashMap<String, List<String>> map = new HashMap<>();
		for (int i = 0; i < strs.length; i++) {
			char[] arrChar = strs[i].toCharArray();
			Arrays.sort(arrChar);

			String key = new String(arrChar);

			if (!map.containsKey(key)) {
				map.put(key, new ArrayList<String>());
			}
			map.get(key).add(strs[i]);
		}

		List<List<String>> result = new ArrayList<List<String>>(map.values());
		return result;

	}
}
