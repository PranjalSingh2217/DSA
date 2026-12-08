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
    public ListNode oddEvenList(ListNode head) {
        if (head == null) return null;

        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        ListNode odd = head;
        ListNode even = head.next;

        while (odd != null) {
            current.next = new ListNode(odd.val);
            current = current.next;
            odd = (odd.next != null) ? odd.next.next : null;
        }

        while (even != null) {
            current.next = new ListNode(even.val);
            current = current.next;
            even = (even.next != null) ? even.next.next : null;
        }

        return dummy.next;
    }
}
