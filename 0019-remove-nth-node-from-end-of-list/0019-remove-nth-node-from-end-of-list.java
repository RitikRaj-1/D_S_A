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
        int len = 0;
        ListNode dummy = head;
        ListNode dummy2 = head;
        ListNode ans = head;
        while (dummy != null) {
            len++;
            dummy = dummy.next;
        }
        int togo = len - n;
        if (togo == 0) {
            return head.next;
        }

        while (togo > 0) {
            if (togo == 1) {
                dummy2.next = dummy2.next.next;
                break;
            }

            togo--;
            dummy2 = dummy2.next;
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna