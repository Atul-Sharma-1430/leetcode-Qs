class Solution {
    public ListNode swapPairs(ListNode head) {

        if (head == null || head.next == null) {
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // pichle wale pair ka last node point krega
        ListNode prev = dummy;

        while (prev.next != null && prev.next.next != null) {

            ListNode first = prev.next;
            ListNode second = first.next;

            // First node ko second node ke next node se connect pahle
            first.next = second.next;

            // fir Second node ko first node se connect  mtlb swap
            second.next = first;

            // Previous node ko second node se connect mtlb new pair  ka head
            prev.next = second;

            // first next pair ka last node ban jayega 
            prev = first;
        }

        return dummy.next;
    }
}
