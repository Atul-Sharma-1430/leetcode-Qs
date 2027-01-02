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
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode leftN = dummy;

        for (int i = 1; i < left; i++) {
            leftN = leftN.next;
        }

        ListNode temp = leftN.next;
        ListNode rightN = temp;

        for (int i = left; i < right; i++) {
            rightN = rightN.next;
        }

        ListNode next = rightN.next;
        rightN.next = null;

        leftN.next = reverseList(temp);
        temp.next = next;

        return dummy.next;
    }
}