class myQueue {
    
    int[] arr;
    int size;
    int last;
    // Constructor
    public myQueue(int n) {
        // Define Data Structures
        this.arr = new int[n];
        this.size = n;
        last = 0;
    }

    public boolean isEmpty() {
        // Check if queue is empty
        return last == 0;
    }

    public boolean isFull() {
        // Check if queue is full
        return last == size;
    }

    public void enqueue(int x) {
        // Enqueue
        arr[last] = x;
        last++;
    }

    public void dequeue() {
        // Dequeue
        int el = arr[0];
        for(int i=0; i<size; i++) {
            if(i == size-1) break;
            arr[i] = arr[i+1];
        }
        last--;
    }

    public int getFront() {
        // Get front element
        if(last == 0) return -1;
        return arr[0];
    }

    public int getRear() {
        // Get last element
        if(last == 0) return -1;
        return arr[last-1];
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna