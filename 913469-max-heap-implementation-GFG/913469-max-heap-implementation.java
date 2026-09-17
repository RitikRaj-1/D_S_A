class maxHeap {
    // ArrayList is used to represent the complete binary tree.
    // For an element at index i:
    // Parent     = (i - 1) / 2
    // Left child = 2 * i + 1
    // Right child = 2 * i + 2
    List<Integer> list;

    // Constructor
    public maxHeap() {
        // Initialize an empty list to store the heap elements.
        this.list = new ArrayList<>();
    }

    public void push(int x) {
        // Add the new element at the end of the list.
        // This maintains the complete binary tree structure.
        list.add(x);

        // The newly inserted element is initially at the last index.
        int ind = list.size() - 1;

        // Heapify Up:
        // Keep comparing the newly inserted element with its parent.
        // If the child is greater than the parent, swap them.
        // Continue moving upward until the max-heap property is restored.
        while (ind > 0) {

            // Find the index of the parent of the current element.
            int parent = (ind - 1) / 2;

            // If parent >= child, the max-heap property is already satisfied.
            // No more swaps are required.
            if (list.get(parent) >= list.get(ind)) {
                break;
            }

            // The child is greater than its parent,
            // so swap them to move the larger element upward.
            int temp = list.get(parent);
            list.set(parent, list.get(ind));
            list.set(ind, temp);

            // After the swap, the element has moved to the parent's position.
            // Continue checking with its new parent.
            ind = parent;
        }
    }

    public void pop() {
        // In a max heap, the maximum element is always at index 0.
        // We need to remove this element while maintaining the heap structure.

        // Get the index of the last element.
        int last = list.size() - 1;

        // Move the last element to the root position.
        // This maintains the complete binary tree structure.
        list.set(0, list.get(last));

        // Remove the last element because its value has already
        // been moved to the root.
        list.remove(last);

        // Start heapifying down from the root.
        int ind = 0;

        // Heapify Down:
        // Compare the current element with its children.
        // If either child is greater, swap with the larger child.
        // Continue until the max-heap property is restored.
        while (true) {

            // Calculate the indices of the left and right children.
            int left = 2 * ind + 1;
            int right = 2 * ind + 2;

            // Initially assume that the current element is the largest.
            int largest = ind;

            // If the left child exists and is greater than the current largest,
            // update 'largest' to point to the left child.
            if (left < list.size() && list.get(left) > list.get(largest)) {
                largest = left;
            }

            // If the right child exists and is greater than the current largest,
            // update 'largest' to point to the right child.
            //
            // Notice that we compare with list.get(largest), not list.get(ind),
            // because the left child may already be larger than the current element.
            if (right < list.size() && list.get(right) > list.get(largest)) {
                largest = right;
            }

            // If the current element is already the largest among itself
            // and its children, the max-heap property is satisfied.
            if (largest == ind) {
                break;
            }

            // Swap the current element with its larger child.
            // For a max heap, we must always move the larger child upward.
            int temp = list.get(largest);
            list.set(largest, list.get(ind));
            list.set(ind, temp);

            // The element has moved down to the child's position.
            // Continue checking from this new position.
            ind = largest;
        }
    }

    public int peek() {
        // The maximum element of a max heap is always at index 0.
        // Return -1 if the heap is empty.
        if (list.size() > 0) {
            return list.get(0);
        }
        return -1;
    }

    public int size() {
        // Return the total number of elements currently present in the heap.
        return list.size();
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna