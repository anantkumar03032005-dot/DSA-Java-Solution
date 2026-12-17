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
    public ListNode findNode(ListNode temp,int k){
        int count=1;
        while(temp!=null){
            if(count==k){
                return temp;
            }
            count++;
            temp=temp.next;

        }
        return temp;

    }

    public ListNode rotateRight(ListNode head, int k) {
        if(head==null||head.next==null||k==0){
            return head;
        }
        ListNode temp=head;
        ListNode tail=head;
        int count=1;


        while(tail.next!=null){
            count++;
            tail=tail.next;
            }
        if(k%count==0){
            return head;
        }
        k=k%count;
        tail.next=head;
        ListNode newtail=findNode(temp,count-k);
        head=newtail.next;

        newtail.next=null;
        
         return head;
    }
}