package Algorithm.LeetCode.LeetCode_2390_Removing_Stars_From_a_String;

import java.util.Stack;

class Solution_MyOwn_Slow {
    public String removeStars(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (!stack.isEmpty() && c == '*') {
                stack.pop();
            } else {
                stack.push(c);
            }
        }

        String res = "";

        while (!stack.isEmpty()) {
            res = stack.pop() + res;
        }

        return res;
    }
}