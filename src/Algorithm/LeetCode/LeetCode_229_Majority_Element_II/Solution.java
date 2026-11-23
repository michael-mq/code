package Algorithm.LeetCode.LeetCode_229_Majority_Element_II;

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        // 1. 初始化 2 个席位（候选人）及各自的票数
        int cand1 = 0, cand2 = 0;
        int count1 = 0, count2 = 0;

        // 2. 第一阶段：三三抵消，筛出最多 2 个幸存者
        for (int num : nums) {
            if (num == cand1) {
                count1++;
            } else if (num == cand2) {
                count2++;
            } else if (count1 == 0) {
                cand1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                cand2 = num;
                count2 = 1;
            } else {
                // 两个席位都有人，且新来的 num 跟它俩都不一样 -> 凑齐 3 个不同数，同归于尽
                count1--;
                count2--;
            }
        }

        // 3. 第二阶段：重新遍历，统计两个幸存者的真实出现次数
        count1 = 0;
        count2 = 0;
        for (int num : nums) {
            if (num == cand1) {
                count1++;
            } else if (num == cand2) {
                count2++;
            }
        }

        // 4. 验证真实票数是否严格大于 n / 3
        List<Integer> res = new ArrayList<>();
        int threshold = nums.length / 3;
        if (count1 > threshold) {
            res.add(cand1);
        }
        if (count2 > threshold) {
            res.add(cand2);
        }

        return res;
    }
}