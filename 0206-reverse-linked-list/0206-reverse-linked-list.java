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

    public ListNode reverseList(ListNode head) {

        // 'pointer' represents the current node we are processing.
        ListNode pointer = head;

        /*
         * 'prev' represents the already reversed portion of the list.
         *
         * Initially, there is no node before the head,
         * so prev is null.
         */
        ListNode prev = null;

        while (pointer != null) {

            /*
             * Save the next node before changing pointer.next.
             *
             * We need this because the next line will reverse
             * the current pointer's link and otherwise we would
             * lose access to the remaining part of the list.
             */
            ListNode front = pointer.next;

            /*
             * Reverse the direction of the current node's link.
             *
             * Originally:
             *     pointer -> front
             *
             * After this:
             *     pointer -> prev
             *
             * This is the actual step that reverses the list.
             */
            pointer.next = prev;

            /*
             * Move prev forward.
             *
             * The current node is now part of the reversed portion,
             * so it becomes the new head of that reversed portion.
             */
            prev = pointer;

            /*
             * Move pointer to the next node in the original list.
             *
             * We use 'front' because pointer.next has already been
             * changed to point backwards.
             */
            pointer = front;
        }

        /*
         * When pointer becomes null, the entire list has been reversed.
         *
         * 'prev' is now pointing to the new head of the reversed list.
         */
        return prev;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna