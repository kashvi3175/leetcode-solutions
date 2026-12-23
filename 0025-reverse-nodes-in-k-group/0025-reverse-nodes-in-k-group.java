
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;

        while (true) {

            //Check if k nodes exist
            ListNode check = prev;

            for (int i = 0; i < k; i++) {
                check = check.next;

                if (check == null) {
                    return dummy.next;
                }
            }

            // Start reversing
            ListNode curr = prev.next;

            // Reverse k nodes
            for (int i = 0; i < k - 1; i++) {

                ListNode next = curr.next;

                curr.next = next.next;
                next.next = prev.next;
                prev.next = next;
            }

            // Move prev to the end of reversed group
            prev = curr;
        }
    }
}
