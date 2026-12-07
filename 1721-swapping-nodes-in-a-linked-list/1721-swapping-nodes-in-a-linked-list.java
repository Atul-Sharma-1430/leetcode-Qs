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
    public ListNode swapNodes(ListNode head, int k) {

        if (head == null || head.next == null) {
            return head;
        }

        ListNode fast = head;
        ListNode first = head;

        // Move fast and first pointer to the kth node from beginning
        for (int i = 0; i < k - 1; i++) {
            fast = fast.next;
            first = first.next;
        }

        // Find kth node from the end using second pointer
        ListNode second = head;

        while (fast.next != null) {
            fast = fast.next;
            second = second.next;
        }

        // Swap the values of both nodes
        int temp = first.val;
        first.val = second.val;
        second.val = temp;

        return head;
    }
}