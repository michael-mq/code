package Algorithm.LeetCode.LeetCode_179_Largest_Number;

import java.util.Arrays;

class Solution {
    public String largestNumber(int[] nums) {
        int n = nums.length;
        String[] strs = new String[n];

        // 1. 数字转字符串
        for (int i = 0; i < n; i++) {
            strs[i] = String.valueOf(nums[i]);
        }

        // 2. 自定义降序排列：谁拼在前面能让整体更大，谁就排前面
        Arrays.sort(strs, (a, b) -> (b + a).compareTo(a + b));

        // 3. 边界特判：防止 [0, 0] 拼出 "00"
        if (strs[0].equals("0")) {
            return "0";
        }

        // 4. 依次拼接结果（也可以直接用 String.join("", strs)）
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s);
        }
        return sb.toString();
    }
}