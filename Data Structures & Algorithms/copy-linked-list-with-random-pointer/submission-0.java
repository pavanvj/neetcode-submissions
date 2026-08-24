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
        Map<Node,Node> m = new HashMap<>();
        // m.put(null,null);
        Node curr = head;
        while(curr!=null){
            Node n = new Node(curr.val);
            m.put(curr,n);
            curr = curr.next;
        }
        curr = head;
        while(curr!=null){
            Node n = m.get(curr);
            n.next = m.get(curr.next);
            n.random = m.get(curr.random);
            curr = curr.next;
        }
        return m.get(head);
    }
}
