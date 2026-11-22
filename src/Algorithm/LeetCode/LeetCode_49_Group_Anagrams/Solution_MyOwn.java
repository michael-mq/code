package Algorithm.LeetCode.LeetCode_49_Group_Anagrams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//class Solution {
//    public List<List<String>> groupAnagrams(String[] strs) {
//        List<List<String>> res = new ArrayList<>();
//        Map<String, List<String>> map = new HashMap<>();
//
//        for (String str : strs) {
//            char[] charArr = str.toCharArray();
//            Arrays.sort(charArr);
//            String sortedStr = new String(charArr);
//            List<String> list = map.computeIfAbsent(sortedStr, k -> new ArrayList<>());
//            list.add(str);
//        }
//
//        res = new ArrayList<>(map.values());
//
//        return res;
//    }
//}

public class Solution_MyOwn {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            String str = sort(strs[i]);

            List<Integer> list = map.computeIfAbsent(str, k -> new ArrayList<>());
            list.add(i);
        }

        List<List<String>> res = new ArrayList<>();

        for (List<Integer> indexList : map.values()) {
            List<String> stringList = new ArrayList<>();
            res.add(stringList);

            for (int i : indexList) {
                stringList.add(strs[i]);
            }
        }

        return res;
    }

    private String sort(String str) {
        char[] chars = str.toCharArray();

        Arrays.sort(chars);

        return new String(chars);
    }
}