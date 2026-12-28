class Solution {
    public static ListNode reverse(ListNode head) {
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

    public static ListNode findKthNode(ListNode currHead, int k) {
        ListNode temp = currHead;

        while (k > 1 && temp != null) {
            temp = temp.next;
            k--;
        }

        return temp;
    }

    public ListNode reverseKGroup(ListNode head, int k) {

        if (head == null || k <= 1) {
            return head;
        }

        ListNode temp = head;
        ListNode prevNode = null;

        while (temp != null) {
            ListNode kthNode = findKthNode(temp, k);
            if (kthNode == null) {
                if (prevNode != null) {
                    prevNode.next = temp;
                }
                break;
            }

            // storing next node
            ListNode nextNode = kthNode.next;

            // brking link
            kthNode.next = null;

            reverse(temp);

            // if first k elements then setting head
            if (temp == head) {
                head = kthNode;
            }
            // lastnode of prev grp connects to first node of curr grp
            else {
                prevNode.next = kthNode;
            }

            prevNode = temp;
            temp = nextNode;
        }

        return head;























        // if (head == null || head.next == null) {
        //     return head;
        // }

        // Stack<Integer> stack = new Stack<>();

        // ListNode temp = head;

        // ListNode dummy = new ListNode(0);
        // ListNode temp2 = dummy;

        // int count = 0;

        // while (temp != null) {
        //     // Current node ki value stack mein daalenge
        //     stack.push(temp.val);
        //     count++;
        //     temp = temp.next;

        //     // Jab k nodes stack mein aa jayenge
        //     if (count == k) {
        //         // Stack se values nikalenge, jisse order reverse ho jayega
        //         while (count != 0) {
        //             ListNode newNode = new ListNode(stack.pop());
        //             temp2.next = newNode;
        //             temp2 = temp2.next;
        //             count--;
        //         }
        //     }
        // }

        // // Agar last mein k se kam nodes bach gaye Toh unhe original order mein add karenge
        // while (!stack.isEmpty()) {
        //     ListNode newNode = new ListNode(stack.remove(0));
        //     temp2.next = newNode;
        //     temp2 = temp2.next;
        // }

        // return dummy.next;
    }
}