/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {

        if (head == null || head.next == null) {
            return null;
        }

        ListNode slow = head;
        ListNode fast = head;

        // slow 1 step aur fast 2 steps move karega
        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            // Agar dono mil gaye toh cycle exist karti hai
            if (slow == fast) {

                // Slow ko wapas head par le aayenge
                slow = head;

                // Ab dono 1-1 step move karenge
                // Jis node par dono milenge wahi cycle ka starting point hoga
                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                }

                return slow;
            }
        }

        // Agar cycle nahi mili toh null return karenge
        return null;
    }
}