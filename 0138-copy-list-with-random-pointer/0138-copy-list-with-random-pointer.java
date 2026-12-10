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
    while(temp!=null){
        Node copyhead = new Node(temp.val);
        Node next = temp.next;
        temp.next = copyhead;
        copyhead.next = next;
        temp = temp.next.next;        
    }
    temp = head;
    while(temp != null){
        if(temp.random!=null && temp.next!=null){
            temp.next.random = temp.random.next;
        }
        temp = temp.next.next;
    }

    temp = head;
    Node resultHead = head.next;
    Node dummy  = temp.next;
    while(temp!=null){
        temp.next = temp.next.next;
        if(dummy.next != null){ 
            dummy.next = dummy.next.next;
        }
        dummy = dummy.next;
        temp = temp.next; 
    }

    return resultHead;











    }
}