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
    if (head==null){
        return null;
    }
    Node temp = head;
    Node copyhead = new Node(head.val);
    Node dummy = copyhead ;  
    HashMap<Node, Node> hm = new HashMap<>();
    hm.put(null, null);
    hm.put(temp,dummy);
    while(temp!=null){
        Node oldNode = temp.next; 
        Node newNode=null;
        if(oldNode!=null){
            newNode = new Node(oldNode.val);
        } 
        dummy.next = newNode;
        dummy = dummy.next;
        temp = temp.next; 
        hm.put(oldNode, newNode);
    }

    temp = head;
    dummy = copyhead;

    while(temp!=null){
        dummy.random = hm.get(temp.random);
        temp = temp.next;
        dummy = dummy.next;
    }

    return copyhead;
    }
}