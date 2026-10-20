/*
class Node {
    int data;
    Node next;

    Node(int d)
    {
        data = d;
        next = null;
    }
}*/

class Solution {
    public Node segregate(Node head) {
        // Create dummy head nodes for the three separate lists:
        // one for 0s, one for 1s, and one for 2s.
        Node zeroHead = new Node(-1);
        Node oneHead = new Node(-1);
        Node twoHead = new Node(-1);

        // These pointers track the last node in each list,
        // allowing us to append new nodes efficiently.
        Node zero = zeroHead;
        Node one = oneHead;
        Node two = twoHead;

        // Traverse the original linked list without creating
        // new data nodes; we reuse the existing nodes.
        Node temp = head;

        while (temp != null) {
            if (temp.data == 0) {
                // Append the current node to the list of 0s.
                zero.next = temp;
                zero = zero.next;
            } else if (temp.data == 1) {
                // Append the current node to the list of 1s.
                one.next = temp;
                one = one.next;
            } else {
                // Append the current node to the list of 2s.
                two.next = temp;
                two = two.next;
            }

            // Move to the next node in the original list.
            temp = temp.next;
        }

        // Connect the 0s list to the 1s list if it exists;
        // otherwise, connect it directly to the 2s list.
        // If neither exists, terminate the 0s list.
        zero.next = oneHead.next != null
                ? oneHead.next
                : twoHead.next != null
                    ? twoHead.next
                    : null;

        // Connect the 1s list to the 2s list if it exists.
        // If there are no 2s, terminate the 1s list.
        one.next = twoHead.next != null ? twoHead.next : null;

        // Explicitly terminate the 2s list to prevent any
        // leftover links from the original list forming a cycle.
        two.next = null;

        // Return the first actual node, skipping the dummy head.
        return zeroHead.next;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna