package Algorithm.LeetCode.LeetCode_692_Top_K_Frequent_Words;

import java.util.*;

class Solution_NlogK {
    public List<String> topKFrequent(String[] words, int k) {
        // 1. 统计每个单词的频率
        Map<String, Integer> countMap = new HashMap<>();
        for (String word : words) {
            countMap.put(word, countMap.getOrDefault(word, 0) + 1);
        }

        // 2. 构建最小堆：频率小的在堆顶；频率相同时，字典序大的在堆顶
        PriorityQueue<String> minHeap = new PriorityQueue<>((w1, w2) -> {
            int freq1 = countMap.get(w1);
            int freq2 = countMap.get(w2);
            if (freq1 != freq2) {
                return freq1 - freq2; // 频率升序
            }
            return w2.compareTo(w1);  // 字典序降序
        });

        // 3. 维护大小为 k 的堆
        for (String word : countMap.keySet()) {
            minHeap.offer(word);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        // 4. 依次弹出堆顶并头插，直接得到从高到低的顺序，省去 Collections.reverse()
        LinkedList<String> result = new LinkedList<>();
        while (!minHeap.isEmpty()) {
            result.addFirst(minHeap.poll());
        }

        return result;
    }
}