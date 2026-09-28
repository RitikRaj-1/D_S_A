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

    public ListNode reverseKGroup(ListNode head, int k) {

        /*
         * prevLast points to the last node of the previously reversed group.
         *
         * It is initially set to head, but for the first group it is not
         * actually used to connect anything because there is no previous group.
         */
        ListNode prevLast = head;

        /*
         * temp points to the first node of the group we are currently
         * trying to reverse.
         */
        ListNode temp = head;

        while (temp != null) {

            /*
             * Find the kth node starting from temp.
             *
             * If kth is null, there are fewer than k nodes remaining,
             * so this last group must remain unchanged.
             */
            ListNode kth = findKth(temp, k);

            if (kth == null) {

                /*
                 * Connect the last reversed group to the remaining
                 * unreversed nodes.
                 *
                 * Example:
                 * 3 → 2 → 1    4 → 5
                 *          ↑
                 *       prevLast
                 *
                 * If 4 and 5 cannot form a complete group of k,
                 * leave them as they are.
                 */
                if (prevLast != null) {
                    prevLast.next = temp;
                }

                break;
            }

            /*
             * Save the node immediately after the current group.
             *
             * We need this because the next operation will disconnect
             * kth from the remaining list.
             */
            ListNode nextNode = kth.next;

            /*
             * Temporarily separate the current group from the rest
             * of the linked list.
             *
             * Example:
             *
             * Before:
             * 1 → 2 → 3 → 4 → 5
             *
             * If kth = 3:
             * 1 → 2 → 3 → null    4 → 5
             */
            kth.next = null;

            /*
             * Reverse the current group.
             *
             * Example:
             * 1 → 2 → 3
             *
             * becomes:
             * 3 → 2 → 1
             *
             * 'temp' still points to 1, which is now the last
             * node of the reversed group.
             */
            reverse(temp);

            /*
             * If temp == head, we are reversing the FIRST group.
             *
             * The original head is no longer the first node after
             * reversal, so update head to kth.
             *
             * Example:
             * Before: head → 1 → 2 → 3
             * After:  head → 3 → 2 → 1
             */
            if (temp == head) {
                head = kth;
            } else {

                /*
                 * This is a later group.
                 *
                 * prevLast is the last node of the previous reversed group.
                 * Connect it to kth, which is the new first node of
                 * the current reversed group.
                 *
                 * Example:
                 *
                 * Previous group:
                 * 3 → 2 → 1
                 *          ↑
                 *       prevLast
                 *
                 * Current reversed group:
                 * 6 → 5 → 4
                 *
                 * Connect:
                 * 1 → 6
                 */
                prevLast.next = kth;
            }

            /*
             * After reversing the current group, 'temp' is now its
             * LAST node.
             *
             * Therefore, it becomes prevLast for the next group.
             */
            prevLast = temp;

            /*
             * Move temp to the first node of the next group.
             *
             * We saved this earlier because kth.next was changed
             * while separating the current group.
             */
            temp = nextNode;
        }

        // Return the head of the completely processed list.
        return head;
    }


    private void reverse(ListNode head) {

        // prev represents the already reversed portion.
        ListNode prev = null;

        // pointer represents the current node being reversed.
        ListNode pointer = head;

        while (pointer != null) {

            /*
             * Save the next node before changing pointer.next.
             * Otherwise, we would lose access to the remaining list.
             */
            ListNode front = pointer.next;

            /*
             * Reverse the current node's pointer.
             *
             * Instead of:
             * pointer → front
             *
             * it becomes:
             * pointer → prev
             */
            pointer.next = prev;

            // Move prev forward to the current node.
            prev = pointer;

            /*
             * Move to the next node in the original list.
             * We use front because pointer.next now points backwards.
             */
            pointer = front;
        }
    }


    private ListNode findKth(ListNode head, int k) {

        /*
         * dummy starts at the first node of the group.
         *
         * Since this node itself counts as the 1st node,
         * we only need to move k - 1 positions to reach the kth node.
         */
        ListNode dummy = head;

        // Account for the fact that dummy is already at position 1.
        k--;

        /*
         * Move through the list until:
         * 1. We have moved k - 1 positions, or
         * 2. We reach null before finding k nodes.
         */
        while (dummy != null && k-- > 0) {
            dummy = dummy.next;
        }

        /*
         * Returns:
         * - kth node if at least k nodes are available
         * - null if fewer than k nodes remain
         */
        return dummy;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna