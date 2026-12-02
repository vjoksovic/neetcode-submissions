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
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode res = new ListNode(0);
        ListNode curr = res;

        while (true) {
            int min = -1;
            for (int i = 0; i < lists.length; i++) {
                if (lists[i] == null)
                    continue;
                else if (min==-1 || lists[i].val < lists[min].val)
                    min = i;
            }
            
            if (min == -1)
                break;

            curr.next = lists[min];
            curr = curr.next;
            lists[min] = lists[min].next;
            
        }
        return res.next;
    }
}
