package Algorithm.LeetCode.LeetCode_2390_Removing_Stars_From_a_String;

import java.util.ArrayDeque;
import java.util.Deque;

class Solution_1 {
    public String removeStars(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (!stack.isEmpty() && c == '*') {
                stack.pop();
            } else {
                stack.push(c);
            }
        }

        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }

        // 栈弹出是逆序的，最后统一反转一次即可
        return sb.reverse().toString();
    }
}