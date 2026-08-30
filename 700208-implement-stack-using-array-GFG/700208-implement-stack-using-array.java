class myStack {
    
    int[] arr;
    int size;
    int index;

    public myStack(int n) {
        // Define Data Structures
        this.arr = new int[n];
        this.size = n;
        this.index = 0;
    }

    public boolean isEmpty() {
        // check if the stack is empty
        return index == 0;
    }

    public boolean isFull() {
        // check if the stack is full
        return index == size;
    }

    public void push(int x) {
        // Inserts x at the top of the stack
        arr[index] = x;
        index++;
    }

    public void pop() {
        // Removes an element from the top of the stack
        int peekInd = index-1;
        if(peekInd < 0) {
            return;
        }
        arr[peekInd] = -1;
        index--;
    }

    public int peek() {
        // Returns the top element of the stack
        int peekInd = index-1;
        if(peekInd < 0) {
            return -1;
        }
        return arr[peekInd];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna