package Algorithm.LeetCode.LeetCode_76_Minimum_Window_Substring;

class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) {
            return "";
        }

        // ASCII 字符集大小：记录目标字符串 t 的字符需求，以及当前窗口内的字符计数
        int[] need = new int[128];
        int[] window = new int[128];

        int required = 0; // t 中不同字符的种类总数
        for (char c : t.toCharArray()) {
            if (need[c] == 0) {
                required++;
            }
            need[c]++;
        }

        int left = 0, right = 0;
        int valid = 0; // 当前窗口中已经满足数量要求的字符种类数

        // 记录最小覆盖子串的起始位置和长度
        int start = 0;
        int minLen = Integer.MAX_VALUE;

        while (right < s.length()) {
            // 1. 即将移入窗口的字符
            char c = s.charAt(right);
            right++; // 右移窗口（维持左闭右开区间 [left, right)）

            // 更新窗口内数据
            if (need[c] > 0) {
                window[c]++;
                // 只有当数量“恰好”达到需求时，valid 才加 1（超出需求不重复增加）
                if (window[c] == need[c]) {
                    valid++;
                }
            }

            // 2. 判断左侧窗口是否需要收缩
            while (valid == required) {
                // 更新最小覆盖子串记录
                if (right - left < minLen) {
                    start = left;
                    minLen = right - left;
                }

                // 即将移出窗口的字符
                char d = s.charAt(left);
                left++; // 左移窗口

                // 更新窗口内数据
                if (need[d] > 0) {
                    // 移出前恰好满足要求，移出后就少了一个，valid 减 1
                    if (window[d] == need[d]) {
                        valid--;
                    }
                    window[d]--;
                }
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}