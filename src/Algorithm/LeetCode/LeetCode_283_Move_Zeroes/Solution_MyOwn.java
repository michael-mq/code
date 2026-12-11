package Algorithm.LeetCode.LeetCode_283_Move_Zeroes;

class Solution_MyOwn {
    public void moveZeroes(int[] nums) {
        int i = 0;

        for (int j = 0; j < nums.length; j++) {
            while (i < j && nums[i] != 0) {
                i++;
            }

            if (nums[j] != 0) {
                swap(nums, i, j);
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j]= tmp;
    }
}