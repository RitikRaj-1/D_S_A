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
        int carry = 0;
        ListNode dummy1 = l1;
        ListNode dummy2 = l2;
        ListNode ans = new ListNode();
        ListNode dummy = ans;
        while (dummy1 != null && dummy2 != null) {
            int val1 = dummy1.val;
            int val2 = dummy2.val;
            int num = val1 + val2 + carry;
            if (num >= 10) {
                num = num - 10;
                carry = 1;
            } else {
                carry = 0;
            }
            ans.next = new ListNode(num);
            ans = ans.next;
            dummy1 = dummy1.next;
            dummy2 = dummy2.next;
        }
        while(dummy1 != null) {
            int num = dummy1.val + carry;
            if (num >= 10) {
                num = num - 10;
                carry = 1;
            } else {
                carry = 0;
            }
            ans.next = new ListNode(num);
            ans = ans.next;
            dummy1 = dummy1.next;
        }
        while(dummy2 != null) {
            int num = dummy2.val + carry;
            if (num >= 10) {
                num = num - 10;
                carry = 1;
            } else {
                carry = 0;
            }
            ans.next = new ListNode(num);
            ans = ans.next;
            dummy2 = dummy2.next;
        }
        if (carry > 0) {
            ans.next = new ListNode(carry);
        }
        return dummy.next;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna