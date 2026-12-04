class MyHashSet {
    int DEFAULT_CAPACITY = 16;
    float DEFAULT_RESIZE_THRESHOLD = 0.75f;

    Integer[] bucket;
    int capacity;
    int size;
    
    public MyHashSet() {
        this.bucket = new Integer[DEFAULT_CAPACITY];
        this.capacity = DEFAULT_CAPACITY;
        this.size = 0;
    }
    
    public void add(int key) {
        resize();
        int index = key % capacity;
        for (int i = index; i < capacity; i++) {
            if (bucket[i] != null && bucket[i].equals(key)) return;
            if (bucket[i] == null) {
                bucket[i] = key;
                size++;
                return;
            } 
        }
        for (int i = 0; i < index; i++) {
            if (bucket[i] == null) {
                if (bucket[i] != null && bucket[i].equals(key)) return;
                bucket[i] = key;
                size++;
                return;
            } 
        }
    }
    
    public void remove(int key) {
        int index = key % capacity;
        for (int i = index; i < capacity; i++) {
            if (bucket[i] != null && bucket[i].equals(key)) {
                bucket[i] = null;
                size--;
                return;
            } 
        }
        for (int i = 0; i < index; i++) {
            if (bucket[i] != null && bucket[i].equals(key)) {
                bucket[i] = null;
                size--;
                return;
            } 
        }
    }
    
    public boolean contains(int key) {
        int index = key % capacity;
        for (int i = index; i < capacity; i++) {
            if (bucket[i] != null && bucket[i].equals(key)) return true;
        }
        for (int i = 0; i < index; i++) {
            if (bucket[i] != null && bucket[i].equals(key)) return true;
        }
        return false;
    }

    private void resize() {
        if (size >= capacity*DEFAULT_RESIZE_THRESHOLD) {
            int oldCapacity = capacity;
            int newCapacity = capacity*2;
            Integer[] oldBucket = bucket;
            bucket = new Integer[newCapacity];
            capacity = newCapacity;
            size = 0;
            for (int i = 0; i < oldCapacity; i++) {
                if (oldBucket[i] != null){
                    add(oldBucket[i]);
                }
            }
        }
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */