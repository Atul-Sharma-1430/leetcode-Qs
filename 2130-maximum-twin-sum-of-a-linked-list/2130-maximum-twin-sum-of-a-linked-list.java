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
    public int pairSum(ListNode head) {

        ListNode slow = head;
        ListNode fast = head.next;

        Stack<Integer> stack = new Stack<>();

        while (fast.next != null) {
            stack.push(slow.val);
            slow = slow.next;
            fast = fast.next.next;
        }

        stack.push(slow.val);
        slow = slow.next;

        int max = Integer.MIN_VALUE;

        while (slow != null) {
            max = Math.max(max, stack.pop() + slow.val);
            slow = slow.next;
        }

        return max;
    }
}