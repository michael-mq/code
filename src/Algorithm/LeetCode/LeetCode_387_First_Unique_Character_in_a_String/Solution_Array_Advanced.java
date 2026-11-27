package Algorithm.LeetCode.LeetCode_387_First_Unique_Character_in_a_String;

import java.util.Arrays;

class Solution_Array_Advanced {
    public int firstUniqChar(String s) {
        int[] freq = new int[26];

        Arrays.fill(freq, -1);

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (freq[c - 'a'] == -1) {
                freq[c - 'a'] = i;
            } else {
                freq[c - 'a'] = -2;
            }
        }

        int min = s.length();

        for (int n : freq) {
            if (n >= 0) {
                min = Math.min(min, n);
            }
        }

        return min == s.length() ? -1 : min;
    }
}