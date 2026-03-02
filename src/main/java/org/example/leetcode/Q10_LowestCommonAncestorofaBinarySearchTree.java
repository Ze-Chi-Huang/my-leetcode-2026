package org.example.leetcode;

public class Q10_LowestCommonAncestorofaBinarySearchTree {
    // 1. 「最近共同祖先」(LCA)
    // 在一棵樹中，兩個節點 $p$ 和 $q$ 的 最近共同祖先 (Lowest Common Ancestor) 是指
    // 它是 p 和 q 的共同祖先（也就是說，p 和 q 都在它的子樹下）。
    // 2. 二元搜尋樹 (BST)
    // 在 BST 中，對於任何一個節點，都滿足以下規則：
//        左子樹所有節點的值都 小於 該節點的值。
//        右子樹所有節點的值都 大於 該節點的值。
//        這個特性讓我們不需要遍歷整棵樹，就能快速定位 LCA。
    // 思考: 如何判斷 LCA 在哪？
    //

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int x) {
            val = x;
        }
    }


    public static void main(String[] args) {
        /* 建立範例二元搜尋樹 (BST):
                 6
               /   \
              2     8
             / \   / \
            0   4 7   9
        */
        TreeNode root = new TreeNode(6);
        root.left = new TreeNode(2);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(9);

        // 測試案例 1: 尋找 2 和 8 的 LCA
        TreeNode p1 = root.left;       // 節點 2
        TreeNode q1 = root.right;      // 節點 8
        TreeNode result1 = lowestCommonAncestor(root, p1, q1);
        System.out.println("LCA of 2 and 8 is: " + result1.val); // 預期輸出: 6

        // 測試案例 2: 尋找 2 和 4 的 LCA
        TreeNode p2 = root.left;       // 節點 2
        TreeNode q2 = root.left.right; // 節點 4
        TreeNode result2 = lowestCommonAncestor(root, p2, q2);
        System.out.println("LCA of 2 and 4 is: " + result2.val); // 預期輸出: 2

    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // 利用 BTS 特性
//        1. 如果 p, q 都比 root 小，往左子樹找
//        2. 如果 p, q 都比 root 大，往右子樹找
//        3. 如果一個大、一個小，或者其中一個就是 root，則 root 就是 LCA
        if (p.val < root.val && q.val < root.val) {
            return lowestCommonAncestor(root.left, p, q);
        }

        if (p.val > root.val && q.val > root.val) {
            return lowestCommonAncestor(root.right, p, q);
        }

        return root;
    }
}
