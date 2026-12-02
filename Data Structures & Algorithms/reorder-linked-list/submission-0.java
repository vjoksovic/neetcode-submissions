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
       ListNode head1 = head;
       ListNode head2 = head;
       int mid = 0;

       while (head2 != null && head2.next != null) {
           head1 = head1.next;
           head2 = head2.next.next;
           mid++;
       }

       head1 = head;
       ListNode curr1 = head1;
       for (int i=0; i<mid; i++) {
           curr1 = curr1.next;
       }
       ListNode temp = curr1.next;
       curr1.next=null;

       head2 = temp;
       ListNode curr2 = head2;
       ListNode prev = null;
       while (curr2 != null) {
           ListNode temp2 = curr2.next;
           curr2.next = prev;
           prev = curr2;
           curr2 = temp2;
       }
       head2 = prev;

       curr1 = head1;
       curr2 = head2;
       while (curr2 != null) {
           ListNode temp3 = curr1.next;
           ListNode temp4 = curr2.next;
           curr1.next=curr2;
           curr2.next=temp3;
           curr1=temp3;
           curr2=temp4;
       }
  
    }
}
