class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        int size = 0;
        ListNode temp = head;

        while (temp != null) {
            size++;
            temp = temp.next;
        }

        ListNode dummy = new ListNode(-1);
        dummy.next = head;

        int groups = size / k;

        ListNode temphead = dummy;

        for (int i = 0; i < groups; i++) {

            ListNode headNode = temphead.next;
            ListNode tailnode = headNode;

            // Find the last node of the current group
            for (int j = 1; j < k; j++) {
                tailnode = tailnode.next;
            }

            // Reverse the current group
            ListNode n = reverse(headNode, tailnode);

            // Connect previous group to reversed group
            temphead.next = n;

            // Move to the last node of the reversed group
            temphead = headNode;
        }

        return dummy.next;
    }

    public ListNode reverse(ListNode head, ListNode tail) {
        ListNode curr = head;
        ListNode stop = tail.next;
        ListNode prev = stop;

        while (curr != stop) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }
}