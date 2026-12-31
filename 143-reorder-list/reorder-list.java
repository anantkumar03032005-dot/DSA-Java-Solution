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
    public void reorderList(ListNode head) {
        if(head==null||head.next==null){
            return ;
        }

        // first i am finding middle 

        ListNode slow=head;
        ListNode fast=head;
        while(fast.next!=null&&fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;

        }

        //now riverse the elments after middle
        ListNode pre=null;
        ListNode curr=slow.next;
        
        ListNode next;
        while(curr!=null){
            ListNode second=pre;
            next=curr.next;
            curr.next=pre;
            pre=curr;
            curr=next;
        }

    //pehle half ko alag karo
    slow.next=null;

    //merge both
    ListNode first=head;
    ListNode second=pre;
    while(second!=null){
        ListNode temp1=first.next;
        ListNode temp2=second.next;
        first.next=second;
        second.next=temp1;
        first=temp1;
        second=temp2;
    }


    

        


        
    }
}