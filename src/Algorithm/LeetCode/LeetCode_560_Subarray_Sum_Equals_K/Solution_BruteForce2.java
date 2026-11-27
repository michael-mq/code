package Algorithm.LeetCode.LeetCode_560_Subarray_Sum_Equals_K;

class Solution_BruteForce2 {
    public int subarraySum(int[] nums, int k) {
        int len = nums.length;

        int res = 0;

        for (int i = 0; i < len; i++) {
            int sum = nums[i];

            if (sum == k) {
                res++;
            }

            for (int j = i + 1; j < len; j++) {
                sum += nums[j];

                if (sum == k) {
                    res++;
                }
            }
        }

        return res;
    }
}