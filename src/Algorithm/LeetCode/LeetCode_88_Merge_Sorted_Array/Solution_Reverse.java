package Algorithm.LeetCode.LeetCode_88_Merge_Sorted_Array;

public class Solution_Reverse {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        m--;
        n--;

        int i = nums1.length - 1;

        while (m >= 0 && n >= 0) {
            if (nums1[m] > nums2[n]) {
                nums1[i--] = nums1[m--];
            } else {
                nums1[i--] = nums2[n--];
            }
        }

        // 只有 nums2 还没搬完时才需要继续拷贝；若 n < 0 则直接结束
        while (n >= 0) {
            nums1[i--] = nums2[n--];
        }
    }
}
