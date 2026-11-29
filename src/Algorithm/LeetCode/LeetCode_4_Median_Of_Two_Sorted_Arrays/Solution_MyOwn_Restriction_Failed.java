package Algorithm.LeetCode.LeetCode_4_Median_Of_Two_Sorted_Arrays;

import java.util.PriorityQueue;

class Solution_MyOwn_Restriction_Failed {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int n1 : nums1) {
            pq.add(n1);
        }

        for (int n2 : nums2) {
            pq.add(n2);
        }

        boolean isEven = (m + n) % 2 == 0;

        double res = 0;

        if (isEven) {
            for (int i = 0; i < (m + n) / 2 - 1; i++) {
                pq.poll();
            }

            res = (pq.poll() + pq.poll()) / 2.0;
        } else {
            for (int i = 0; i < (m + n) / 2; i++) {
                pq.poll();
            }

            res = pq.poll();
        }

        return res;


    }
}