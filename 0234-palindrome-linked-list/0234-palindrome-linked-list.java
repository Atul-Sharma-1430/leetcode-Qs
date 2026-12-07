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
    public static ListNode reverse(ListNode node) {
        ListNode prev = null;

        ListNode curr = node;
        ListNode next = null;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) {
            return true;
        }

        ListNode slow = head;
        ListNode fast = head.next;

        // Find the middle node
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode secondHalf = reverse(slow.next);

        fast = secondHalf;
        slow = head;

        while (fast != null) {
            if (slow.val != fast.val) {
                reverse(secondHalf);
                return false;
            }

            slow = slow.next;
            fast = fast.next;
        }
        reverse(secondHalf);

        return true;

















        // uses extra space
        // // calculate length first
        // ListNode temp = head;
        // int len = 0;

        // while (temp != null) {
        //     temp = temp.next;
        //     len++;
        // }

        // if (len == 1) {
        //     return true;
        // }

        // // array to store half elements
        // int[] array = new int[len / 2];

        // // using slow fast ptr reach middle
        // ListNode slow = head;
        // ListNode fast = head;

        // int i = 0;
        // while (fast != null && fast.next != null) {
        //     array[i++] = slow.val;
        //     slow = slow.next;
        //     fast = fast.next.next;
        // }

        // // odd length mein middle element skip 
        // if (len % 2 != 0) {
        //     slow = slow.next;
        // }

        // // i from last index of array
        // i = array.length - 1;

        // // compare elem from end of array with next nodes from middle
        // while (slow != null) {
        //     if (slow.val != array[i--]) {
        //         return false;
        //     }
        //     slow = slow.next;
        // }

        // return true;
    }
}