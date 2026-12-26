package com.tungdt.leetcode.hashmap;

import java.util.HashMap;

public class ContainsDuplicate {
	
	
	public static void main(String[] args) {
		int[] nums = {1, 2,  3, 4};
		
		System.out.println(hasDuplicate(nums));
	}
	
	public static boolean hasDuplicate(int[] nums) {
		HashMap<Integer, Integer> hashTable = new HashMap<Integer, Integer>();
		for(int i = 0; i<nums.length; i++) {
			if(hashTable.put(nums[i], nums[i]) != null) {
				return true;
			}
		}
		return false;
    }
}
