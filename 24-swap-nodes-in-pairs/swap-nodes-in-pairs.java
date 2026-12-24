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
    public ListNode swapPairs(ListNode head) {
        ListNode dummy =new ListNode(0);
        dummy.next=head;
       ListNode temp=dummy;
       if(head==null||head.next==null){
        return head;
       }
        ListNode slow=head;
       
        while(slow!=null&&slow.next!=null){
            ListNode fast=slow.next;
            temp.next=fast;
            slow.next=fast.next;
            fast.next=slow;

            temp=slow;
            slow=slow.next;      
            
        }

        return dummy.next;
    }
}