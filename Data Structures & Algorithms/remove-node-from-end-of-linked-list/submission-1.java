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
       public static ListNode reorder(ListNode head) {
        ListNode curr = head;
        ListNode prev = null;
        while (curr != null) {
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        return prev;
    }

    public static ListNode removeNthFromEnd(ListNode head, int n) {
      if (head == null || head.next == null) return null;
        head = reorder(head);
        ListNode curr = head;
        ListNode prev = null;

        int i = 0;
        while (i < n-1) {
           i++;
           prev = curr;
           curr = curr.next;
        }

        if (prev == null)
            head = head.next;
        else
            prev.next = curr.next;
        return reorder(head);
    }
}
