package Algorithm.LeetCode.LeetCode_229_Majority_Element_II;

import java.util.*;

class Solution_MyOwn {
    public List<Integer> majorityElement(int[] nums) {
        int count = nums.length / 3;

        Map<Integer, Integer> map = new HashMap<>();
        Set<Integer> set = new HashSet<>();

        for (int n : nums) {
            map.put(n, map.getOrDefault(n, 0) + 1);

            if (map.get(n) > count) {
                set.add(n);
            }
        }

        return new ArrayList<Integer>(set);
    }
}