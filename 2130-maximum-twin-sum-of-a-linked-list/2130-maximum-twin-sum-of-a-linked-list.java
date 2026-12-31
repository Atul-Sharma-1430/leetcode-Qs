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
    public static ListNode reverse(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode prev = null;
        ListNode temp = head;

        while (temp != null) {
            ListNode next = temp.next;
            temp.next = prev;
            prev = temp;
            temp = next;
        }

        return prev;
    }

    public int pairSum(ListNode head) {
        ListNode slow = head;
        ListNode fast = slow.next;

        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        slow.next = reverse(slow.next);

        fast = slow.next;
        slow = head;

        int max = Integer.MIN_VALUE;

        while (fast != null) {
            max = Math.max(max, fast.val + slow.val);
            fast = fast.next;
            slow = slow.next;
        }

        return max;












        // ListNode slow = head;
        // ListNode fast = head.next;

        // Stack<Integer> stack = new Stack<>();

        // while (fast.next != null) {
        //     stack.push(slow.val);
        //     slow = slow.next;
        //     fast = fast.next.next;
        // }

        // stack.push(slow.val);
        // slow = slow.next;

        // int max = Integer.MIN_VALUE;

        // while (slow != null) {
        //     max = Math.max(max, stack.pop() + slow.val);
        //     slow = slow.next;
        // }

        // return max;
    }
}