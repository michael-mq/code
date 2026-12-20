package Algorithm.LeetCode.LeetCode_2390_Removing_Stars_From_a_String;

class Solution {
    public String removeStars(String s) {
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '*') {
                // 遇到星号：删除栈顶（末尾）字符
                sb.deleteCharAt(sb.length() - 1);
            } else {
                // 普通字符：入栈（追加到末尾）
                sb.append(c);
            }
        }
        
        return sb.toString();
    }
}