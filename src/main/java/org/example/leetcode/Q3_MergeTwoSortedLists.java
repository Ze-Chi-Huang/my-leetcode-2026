package org.example.leetcode;

public class Q3_MergeTwoSortedLists {

    public static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public static void main(String[] args) {
        ListNode list1 = new ListNode(1);
        list1.next = new ListNode(2);
        list1.next.next = new ListNode(4);

        ListNode list2 = new ListNode(1);
        list2.next = new ListNode(3);
        list2.next.next = new ListNode(5);

        ListNode listNode = mergeTwoLists(list1, list2);
        System.out.println(listNode);
    }

    //        Input: list1 = [1,2,4], list2 = [1,3,4]
//        Output: [1,1,2,3,4,4]
    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // 思考:  左右兩個ListNode 依次比大小，小的就放進去
        ListNode merged = new ListNode();
        ListNode current = merged;


        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                // 把左邊放進去
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }

        // 任一方為空
        if (list1 != null) {
            current.next = list1;
        }

        if (list2 != null) {
            current.next = list2;
        }

        return merged.next;
    }
}
