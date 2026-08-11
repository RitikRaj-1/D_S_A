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
    public boolean isPalindrome(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        ListNode curr = head;
        while(fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode endNode = reverse(slow);
        while (endNode != null && curr != null) {
            if(endNode.val != curr.val) return false;
            endNode = endNode.next;
            curr = curr.next;
        }
        return true;
        
    }
    private ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode h1 = head;
        while(h1 != null) {
            ListNode front = h1.next;
            h1.next = prev;
            prev = h1;
            h1 = front;
        }
        return prev;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna