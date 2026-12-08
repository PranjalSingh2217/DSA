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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        ListNode point1=dummy;
        ListNode point2=dummy;
        //if(head.next==null) return null;
        for(int i=1;i<=n;i++){
            point2=point2.next;
            
        }
        while(point2.next!=null){

            point1=point1.next;
            point2=point2.next;
        }
        point1.next=point1.next.next;

        return dummy.next;
    }
}