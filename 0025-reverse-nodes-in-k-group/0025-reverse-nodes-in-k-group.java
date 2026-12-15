class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {

        if (head == null || head.next == null) {
            return head;
        }

        Stack<Integer> stack = new Stack<>();

        ListNode temp = head;

        ListNode dummy = new ListNode(0);
        ListNode temp2 = dummy;

        int count = 0;

        while (temp != null) {
            // Current node ki value stack mein daalenge
            stack.push(temp.val);
            count++;
            temp = temp.next;

            // Jab k nodes stack mein aa jayenge
            if (count == k) {
                // Stack se values nikalenge, jisse order reverse ho jayega
                while (count != 0) {
                    ListNode newNode = new ListNode(stack.pop());
                    temp2.next = newNode;
                    temp2 = temp2.next;
                    count--;
                }
            }
        }

        // Agar last mein k se kam nodes bach gaye Toh unhe original order mein add karenge
        while (!stack.isEmpty()) {
            ListNode newNode = new ListNode(stack.remove(0));
            temp2.next = newNode;
            temp2 = temp2.next;
        }

        return dummy.next;
    }
}