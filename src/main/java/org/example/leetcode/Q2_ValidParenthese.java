package org.example.leetcode;

import java.util.*;

public class Q2_ValidParenthese {
//    Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.
//
//    An input string is valid if:
//
//    Open brackets must be closed by the same type of brackets.
//    Open brackets must be closed in the correct order.
//    Every close bracket has a corresponding open bracket of the same type.
//
//
//    Example 1:
//    Input: s = "()"
//    Output: true
//
//    Example 2:
//    Input: s = "()[]{}"
//    Output: true

    //    Constraints:
//    1 <= s.length <= 104
//    s consists of parentheses only '()[]{}'.
    public static void main(String[] args) {
        String s = "()[]{}";
        System.out.println(isValid(s));
        System.out.println(isValid("([)]"));
    }

    public static boolean isValid(String s) {
        // 思考: 反向壓棧: 遇到左括號時，直接把對應的右括弧壓入stack，這樣遇到右括號時，只要判斷 pop() 出來的字元是否等於當前字元即可。
//        使用 ArrayDeque 來實作 Stack
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(')');
            } else if (c == '[') {
                stack.push(']');
            } else if (c == '{') {
                stack.push('}');
            } else {
                if (stack.isEmpty() || stack.pop() != c) {
                    return false;
                }
            }
        }
        // 最後不得為空
        return stack.isEmpty();
    }
//    public static boolean isValid(String s) {
//        // 思考: 遇到左邊的就放進去stack，右邊的取出來判斷字元
//        List<Character> left = Arrays.asList('(', '[', '{');
//        Stack<Character> stack = new Stack<>();
//        char[] charArray = s.toCharArray();
//        for (char c : charArray) {
//            if (left.contains(c)) {
//                stack.push(c);
//            } else {
//                if(stack.isEmpty()) return false;
//                Character pop = stack.pop();
//                switch (pop) {
//                    case '(':
//                        if (c != ')') return false;
//                        break;
//                    case '[':
//                        if (c != ']') return false;
//                        break;
//                    case '{':
//                        if (c != '}') return false;
//                        break;
//                }
//            }
//        }
//        // 最後要是空的
//        return stack.isEmpty();
//    }
}
