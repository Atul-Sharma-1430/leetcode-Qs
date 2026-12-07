/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        // One pass solution using slow and fast pointer

        if (head == null) {
            return head;
        }

        ListNode fast = head;

        // Fast ko n steps aage move karenge
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        // Agar fast null hai, toh first node delete karna hai
        if (fast == null) {
            return head.next;
        }

        ListNode slow = head;

        // Slow aur fast dono ko saath move karenge Jab fast last node par hoga slow target node se pehle hoga
        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }

        slow.next = slow.next.next;

        return head;













        // time wise optimal but it solves in two passes
        // if (head == null) {
        //     return null;
        // }

        // int len = 0;
        // ListNode temp = head;

        // // total len
        // while (temp != null) {
        //     len++;
        //     temp = temp.next;
        // }

        // // node to be deleted
        // int node = len - n + 1;

        // if (node == 1) {
        //     return head.next;
        // }

        // len = 0;
        // temp = head;

        // // go to node before that
        // while (len != node - 2) {
        //     len++;
        //     temp = temp.next;
        // }

        // // delete connextion
        // temp.next = temp.next.next;

        // return head;
    }
}