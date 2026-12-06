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
    public ListNode mergeNodes(ListNode head) {
        ListNode ans = new ListNode(0);
        ListNode ansTemp = ans;
        int sum = 0;
        ListNode temp = head;
        while (temp != null) {

            if (temp.val == 0) {
                if (sum != 0) {
                    ListNode newNode = new ListNode(sum);

                    ansTemp.next = newNode;
                    ansTemp = ansTemp.next;
                }
                sum = 0;
                temp = temp.next;
            } else {
                sum += temp.val;
                temp = temp.next;
            }
        }

        return ans.next;
    }
}