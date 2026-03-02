package org.example.leetcode;


public class Q5_ValidPalindrome {

    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panamab";
//        String s1 = s.toLowerCase().replaceAll("[^a-z]", "");
//        System.out.println(s1);
        System.out.println(isPalindrome(s));
    }

    public static boolean isPalindrome(String s) {
        // 思考: 雙指標法，不先清洗
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            // 如果不是字母或數字，就跳過比下一個
            char l = s.charAt(left);
            char r = s.charAt(right);
            if (Character.isLetterOrDigit(l)) {
                left++;
            } else if (Character.isLetterOrDigit(r)) {
                right++;
            } else {
                // 正式的比較了
                if (Character.toLowerCase(l) != Character.toLowerCase(r)) {
                    return false;
                }
                left++;
                right++;
            }
        }

        return true;
    }

//    public static boolean isPalindrome(String s) {
//        if (s.length() == 0) return true;
//        String str = s.toLowerCase().replaceAll("[^a-z0-9]", "");
//        // 思考: 後面翻過來都一樣就是回文
//        char[] charArray = str.toCharArray();
//        for (int i = 0; i < charArray.length; i++) {
//            if (charArray[i] != charArray[charArray.length - 1 - i]) return false;
//        }
//
//        return true;
//    }
}
