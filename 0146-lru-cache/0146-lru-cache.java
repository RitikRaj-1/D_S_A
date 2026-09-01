class LRUCache {
    
    class Node {
        int key;
        int value;
        Node next;
        Node prev;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    HashMap<Integer, Node> map;
    int capacity;
    Node head;
    Node tail;
    public LRUCache(int capacity) {
        this.map = new HashMap<>();
        this.capacity = capacity;

        this.head = new Node(-1, -1);
        this.tail = new Node(-1, -1);

        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)) {
            return -1;
        }
        Node node = map.get(key);
        removeNode(node);
        appendNode(node);

        return node.value;
    }
    
    public void put(int key, int value) {
        boolean hasKey = map.containsKey(key);
        if(hasKey) {
            Node node = map.get(key);
            removeNode(node);
            node.value = value;
            appendNode(node);
            return;
        }
        Node node = new Node(key, value);
        boolean isFull = map.size() == capacity;
        if(isFull) {
            Node toremove = head.next;
            removeNode(toremove);
            map.remove(toremove.key);
        }
        appendNode(node);
        map.put(key, node);
    }

    private void removeNode(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void appendNode(Node node) {
        Node last = tail.prev;

        last.next = node;
        node.prev = last;

        tail.prev = node;
        node.next = tail;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna