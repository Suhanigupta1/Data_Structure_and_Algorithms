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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head.next==null){
            return null;
        }
        int size=0;
        ListNode curNode = head;
        while(curNode!=null){
            curNode = curNode.next;
            size++;
        }
        if(size==n){
            return head.next;
        }
        int indexOfNode = size - n;
        ListNode prevNode = head;
        int i = 1 ;
        while(i < indexOfNode){
            prevNode = prevNode.next;
            i++;
        }
        // ListNode deletnode = prevNode.next;
        prevNode.next = prevNode.next.next;
        // deletnode.next=null;
        return head;
    }
}