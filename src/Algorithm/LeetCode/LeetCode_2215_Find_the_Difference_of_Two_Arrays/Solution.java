package Algorithm.LeetCode.LeetCode_2215_Find_the_Difference_of_Two_Arrays;

import java.util.*;

class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();

        for (int n : nums1) {
            set1.add(n);
        }
        for (int n : nums2) {
            set2.add(n);
        }

        List<Integer> list1 = new ArrayList<>();
        for (int n1 : set1) {
            if (!set2.contains(n1)) {
                list1.add(n1);
            }
        }

        List<Integer> list2 = new ArrayList<>();
        for (int n2 : set2) {
            if (!set1.contains(n2)) {
                list2.add(n2);
            }
        }

        return Arrays.asList(list1, list2);
    }
}