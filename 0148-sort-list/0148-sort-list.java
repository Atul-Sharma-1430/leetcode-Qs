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
    // merge fn
    public static ListNode merge(ListNode left, ListNode right) {

        ListNode temp1 = left;
        ListNode temp2 = right;

        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;

        while (temp1 != null && temp2 != null) {
            if (temp1.val < temp2.val) {
                temp.next = temp1;
                temp = temp1;
                temp1 = temp1.next;
            } else {
                temp.next = temp2;
                temp = temp2;
                temp2 = temp2.next;
            }
        }

        if (temp1 == null) {
            temp.next = temp2;
        }

        if (temp2 == null) {
            temp.next = temp1;
        }

        return dummy.next;
    }

    // to find middle of ll
    public static ListNode findMiddle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    // recursive funtion to apply merge sort
    public static ListNode recur(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        // cal mid first
        ListNode middle = findMiddle(head);

        // left head
        ListNode left = head;
        // right head
        ListNode right = middle.next;

        // brlk the link from middle
        middle.next = null;

        left = recur(left);
        right = recur(right);

        // har brk ke liye vcall hota h 
        return merge(left, right);
    }

    public ListNode sortList(ListNode head) {

        if (head == null || head.next == null) {
            return head;
        }

        return recur(head);
    }
}