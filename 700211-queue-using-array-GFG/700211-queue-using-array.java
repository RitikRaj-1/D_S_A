class myQueue {
    
    int[] arr;
    int size;
    int last;
    int front;
    int count;
    // Constructor
    public myQueue(int n) {
        // Define Data Structures
        this.arr = new int[n];
        this.size = n;
        last = 0;
        front = 0;
        count = 0;
    }

    public boolean isEmpty() {
        // Check if queue is empty
        return count == 0;
    }

    public boolean isFull() {
        // Check if queue is full
        return count == size;
    }

    public void enqueue(int x) {
        // Enqueue
        if(isFull()) return;
        arr[last] = x;
        last = (last+1) % size;
        count++;
    }

    public void dequeue() {
        // Dequeue
        if(isEmpty()) return;
        front = (front+1) % size;
        count--;
    }

    public int getFront() {
        // Get front element
        if(isEmpty()) return -1;
        return arr[front];
    }

    public int getRear() {
        // Get last element
        if(isEmpty()) return -1;
        return arr[(last-1 + size)%size];
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna