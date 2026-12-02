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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode curr1 = l1;
        ListNode curr2 = l2;
        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;
        int num = 0; 

        int v = 0;
        int value =0;
        int mod = 0;  
        while(curr1!=null && curr2!=null){
            value = curr1.val + curr2.val;
            value +=v;
            mod = value % 10;
            v = value / 10;
            curr.next =  new ListNode(mod);
            curr1 = curr1.next;
            curr2 = curr2.next;
            curr = curr.next;
        }
        int val=0;
        while(curr1!=null){
            value = curr1.val;
            value += v;
            mod = value % 10;
            v = value / 10;
            curr.next = new ListNode(mod);   
            curr1 = curr1.next;
            curr = curr.next;
        }

        while(curr2!=null){
            value = curr2.val;
            value += v;
            mod = value % 10;
            v = value / 10;
            curr.next =  new ListNode(mod);   
            curr2 = curr2.next;
            curr = curr.next;
        }
        if (v > 0){
            curr.next = new ListNode(v);
        }
        return dummy.next;
    }
}