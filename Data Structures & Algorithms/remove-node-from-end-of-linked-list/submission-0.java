class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {

        // Step 1: Reverse the linked list
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head = prev;

        // Step 2: Find the nth node
        ListNode before = null;
        ListNode temp = head;

        for (int i = 1; i < n; i++) {
            before = temp;
            temp = temp.next;
        }

        // Step 3: Delete the node
        if (before == null) {
            head = temp.next;
        } else {
            before.next = temp.next;
        }

        // Step 4: Reverse the list again
        prev = null;
        curr = head;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head = prev;

        return head;
    }
}
