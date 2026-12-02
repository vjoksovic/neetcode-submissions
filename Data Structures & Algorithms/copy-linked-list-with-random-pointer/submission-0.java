/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
       public Node copyRandomList(Node head) {
        if (head == null) return null;
        Node curr = head;
        HashMap<Node, Node> map = new HashMap<>();
        while (curr != null) {
            Node copy = new Node(curr.val);
            map.put(curr, copy);
            curr = curr.next;
        }
        curr = head;
        Node copy = map.get(head);
        Node curr1 = copy;
        while (curr != null) {
           curr1.next = map.get(curr.next);
           curr1.random = map.get(curr.random);
           curr = curr.next;
           curr1 = curr1.next;
        }
        return copy;
    }
}
