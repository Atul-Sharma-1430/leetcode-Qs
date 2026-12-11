/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        ListNode temp1 = headA;
        ListNode temp2 = headB;

        while (temp1 != temp2) {

            if (temp1 == null) {
                temp1 = headB;
            } else {
                temp1 = temp1.next;
            }

            if (temp2 == null) {
                temp2 = headA;
            } else {
                temp2 = temp2.next;
            }
        }

        return temp1;






        // ListNode temp1 = headA;
        // ListNode temp2 = headB;

        // int l1 = 0;
        // int l2 = 0;

        // while (temp1 != null) {
        //     temp1 = temp1.next;
        //     l1++;
        // }
        // while (temp2 != null) {
        //     temp2 = temp2.next;
        //     l2++;
        // }

        // int skip = (int) Math.abs(l1 - l2);

        // temp1 = headA;
        // temp2 = headB;

        // if (l1 > l2) {
        //     while (skip != 0) {
        //         temp1 = temp1.next;
        //         skip--;
        //     }
        // } else {
        //     while (skip != 0) {
        //         temp2 = temp2.next;
        //         skip--;
        //     }
        // }

        // while (temp1 != null && temp2 != null) {
        //     if (temp1 == temp2) {
        //         return temp1;
        //     }
        //     temp1 = temp1.next;
        //     temp2 = temp2.next;
        // }

        // return null;

        // sol1 with extra sapvce
        // Set<ListNode> set = new HashSet<>();

        // ListNode temp = headA;
        // while (temp != null) {
        //     set.add(temp);
        //     temp = temp.next;
        // }

        // temp = headB;
        // while (temp != null) {
        //     if (set.contains(temp)) {
        //         return temp;
        //     }   
        //     temp = temp.next;
        // }

        // return null;
    }
}