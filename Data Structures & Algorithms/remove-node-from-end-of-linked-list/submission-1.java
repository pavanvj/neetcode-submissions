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
      ListNode curr = head;
      int size = 0;
      while(curr!=null){
        size++;
        curr=curr.next;
      }
      if(size==1){
        return null;
      }
      size-=n;
      ListNode dummy = new ListNode(0,head);
      curr = dummy;
      for(int i=0;i<size;i++){
        curr=curr.next;
      }
      curr.next=curr.next.next;
      return dummy.next;
    }
}
