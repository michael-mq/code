package Algorithm.LeetCode.LeetCode_16_3Sum_Closest;

import java.util.Arrays;

class Solution_MyOwn {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int minDiff = Integer.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < nums.length; i++) {
            int j = i + 1;
            int k = nums.length - 1;

            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];

                int diff = sum - target;

                if (diff == 0) {
                    return sum;
                }

                if (diff < 0) {
                    if (minDiff > -diff) {
                        ans = sum;
                        minDiff = -diff;
                    }

                    j++;
                } else {
                    if (minDiff > diff) {
                        ans = sum;
                        minDiff = diff;
                    }

                    k--;
                }
            }
        }

        return ans;
    }
}