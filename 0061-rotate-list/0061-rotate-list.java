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
        if(head==null || head.next==null){
            return head;
        }
        ListNode curr=head;
        ListNode tail=head;
        int length=0;
        while(tail.next!=null){
            tail=tail.next;
            length++;
            
        }

        length++;
        k=k%length;
        if(k==0){
            return curr;
        }

        tail.next=curr;
        

        for(int i =0;i<length-k-1;i++){
            

            curr=curr.next;


        }
        ListNode newtail=curr;
        ListNode newhead=newtail.next;

        newtail.next=null;
        return newhead;
    }
}