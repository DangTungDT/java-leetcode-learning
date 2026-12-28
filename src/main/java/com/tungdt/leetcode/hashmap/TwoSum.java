package com.tungdt.leetcode.hashmap;

public class TwoSum {

	public static void main(String[] args) {

	}

	public static int[] twoSum(int[] nums, int target) {
//		HashMap<Integer, Integer> map = new HashMap<>();
//		for(int i = 0; i<nums.length; i++ ) {
//			int numberSelected = target - nums[i];
//			
//			if(map.get(numberSelected) != null && map.get(numberSelected) != i) {
//				if(map.get(numberSelected) > i) return new int[] {i, map.get(numberSelected)};
//				return new int[] {map.get(numberSelected), i};
//			}
//			map.put(nums[i], i);
//		}
//		return new int[] {-1, -1};

		for (int i = 0; i < nums.length - 1; i++) {
			for (int j = i + 1; j < nums.length; j++) {
				if (nums[i] + nums[j] == target) {
					return new int[] { i, j };
				}
			}
		}
		return new int[] { -1, -1 };
	}
}
