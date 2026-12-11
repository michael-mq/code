package Algorithm.LeetCode.LeetCode_1732_Find_the_Highest_Altitude;

class Solution {
    public int largestAltitude(int[] gain) {
        int n = gain.length;

        int maxHeight = 0;

        int height = 0;

        for (int i = 0; i < n; i++) {
            height += gain[i];
            maxHeight = Math.max(maxHeight, height);
        }

        return maxHeight;
    }
}