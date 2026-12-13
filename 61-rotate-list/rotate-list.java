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
    public ListNode rotateRight(ListNode head, int k) {
        int n=1; //no of nodes-1
        if(head==null || head.next==null){
            return head;
        }
        ListNode point,last=point=head;
        while(last.next!=null){
            last=last.next;
            n++;
        }
        k=k%n;
        if(k==0) return head;
        int m=n-(k);
        for(int i=0;i<m-1;i++){
          point=point.next;
        }
        ListNode newh=point.next;
        point.next=null;
        last.next=head;
        return newh;
        
    }
}