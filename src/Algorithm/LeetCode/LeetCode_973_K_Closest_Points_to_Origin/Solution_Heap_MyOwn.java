package Algorithm.LeetCode.LeetCode_973_K_Closest_Points_to_Origin;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

class Solution_Heap_MyOwn {
    public int[][] kClosest(int[][] points, int k) {
        Map<Integer, Double> map = new HashMap<>();

        for (int i = 0; i < points.length; i++) {
            map.put(i, Math.sqrt(Math.pow(points[i][0], 2) + Math.pow(points[i][1], 2)));
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((x1, x2) -> {
            double d1 = map.get(x1);
            double d2 = map.get(x2);
            return Double.compare(d2, d1);
        });

        for (int index : map.keySet()) {
            maxHeap.offer(index);

            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        int[][] ans = new int[k][2];

        for (int[] _ans : ans) {
            int index = maxHeap.poll();
            _ans[0] = points[index][0];
            _ans[1] = points[index][1];
        }

        return ans;
    }
}