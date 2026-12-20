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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy=new ListNode();
        ListNode tail=dummy;
        ListNode temp=head;
        while(temp!=null){
            if(temp.next!=null&&temp.val==temp.next.val){
                while(temp.next!=null&&temp.val==temp.next.val){
                    temp=temp.next;
                }
                temp=temp.next;
            
            }
            
            else{
                tail.next=temp;
                tail=tail.next;
                temp=temp.next;
            }
        }
        tail.next=null;

        return dummy.next;
    }
}