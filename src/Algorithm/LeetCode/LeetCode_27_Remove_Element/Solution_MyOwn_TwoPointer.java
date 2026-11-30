package Algorithm.LeetCode.LeetCode_27_Remove_Element;

class Solution_MyOwn_TwoPointer {
    public int removeElement(int[] nums, int val) {
        int res = nums.length;

        int left = 0, right = nums.length - 1;

        while (left <= right) {
            if (nums[right] == val) {
                right--;
                res--;
            } else if (nums[left] == val) {
                nums[left] = nums[right];
                right--;
                left++;
                res--;
            } else {
                left++;
            }
        }

        return res;
    }
}