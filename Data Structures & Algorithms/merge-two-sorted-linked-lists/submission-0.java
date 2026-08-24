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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode head = new ListNode();
        ListNode res = head;
        while(list1!=null && list2!=null){
           if(list1.val<list2.val){
            ListNode node = new ListNode(list1.val);
            list1 = list1.next;
            head.next = node;
           }else{
             ListNode node = new ListNode(list2.val);
             list2 = list2.next;
            head.next = node;
           }
           head = head.next;
        }
        if(list1==null){
          head.next = list2;
        }else{
            head.next = list1;
        }
        return res.next;
    }
}