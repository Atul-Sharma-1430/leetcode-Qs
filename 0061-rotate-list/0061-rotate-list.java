class Solution {
    public ListNode rotateRight(ListNode head, int val) {

        if (head == null || head.next == null) {
            return head;
        }

        int len = 0;
        ListNode t = head;

        while (t != null) {
            len++;
            t = t.next;
        }

        val = val % len;

        if (val == 0) {
            return head;
        }

        ListNode fast = head;

        while (fast.next != null && val != 0) {
            fast = fast.next;
            val--;
        }

        ListNode slow = head;

        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }

        fast.next = head;
        head = slow.next;
        slow.next = null;

        return head;
    }
}