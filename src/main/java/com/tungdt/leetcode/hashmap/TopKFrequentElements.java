package com.tungdt.leetcode.hashmap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TopKFrequentElements {

	public static void main(String[] args) {

		int[] nums = { 1 };
		int k = 1;

		for (int i : topKFrequent(nums, k)) {
			System.out.print(i + "\t");
		}
	}

	public static int[] topKFrequent(int[] nums, int k) {
		// Tao HashMap va them du lieu vao
		HashMap<Integer, Integer> map = new HashMap<>();
		for (int i = 0; i < nums.length; i++) {
			map.merge(nums[i], 1, Integer::sum);
		}

		// Bucket sort
		List<List<Integer>> buckets = new ArrayList<>();
		for (int i = 0; i < nums.length + 1; i++) {
			buckets.add(new ArrayList<>());
		}

		for (Map.Entry<Integer, Integer> e : map.entrySet()) {
			buckets.get(e.getValue()).add(e.getKey());
		}
		// Tao mang lay k phan tu roi in ra
		int[] result = new int[k];
		int count = 0;
		for (int i = buckets.size() - 1; i > -1; i--) {
			for (int item : buckets.get(i)) {
				result[count++] = item;
				if (count == k)
					return result;
			}
		}
		return result;
	}
}
