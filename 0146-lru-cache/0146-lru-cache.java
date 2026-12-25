class LRUCache {

    class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    HashMap<Integer, Node> map;

    Node dummyHead;
    Node dummyTail;

    int capacity;

    public LRUCache(int capacity) {

        this.capacity = capacity;

        map = new HashMap<>();

        dummyHead = new Node(0, 0);
        dummyTail = new Node(0, 0);

        dummyHead.next = dummyTail;
        dummyTail.prev = dummyHead;
    }

    // Remove node from linked list
    private void remove(Node node) {

        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // Insert node before dummyTail
    private void insert(Node node) {

        Node last = dummyTail.prev;

        last.next = node;
        node.prev = last;

        node.next = dummyTail;
        dummyTail.prev = node;
    }

    // Move node to most recently used position
    private void moveToEnd(Node node) {

        remove(node);
        insert(node);
    }

    public int get(int key) {

        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        moveToEnd(node);

        return node.value;
    }

    public void put(int key, int value) {

        // If key already exists
        if (map.containsKey(key)) {

            Node node = map.get(key);

            node.value = value;

            moveToEnd(node);

        } else {

            Node node = new Node(key, value);

            map.put(key, node);
            insert(node);

            // Check capacity
            if (map.size() > capacity) {

                Node lru = dummyHead.next;

                remove(lru);

                map.remove(lru.key);
            }
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */