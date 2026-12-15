class LRUCache {
    class DoublyLL{
        int key;
        int value;
        DoublyLL prev;
        DoublyLL next;
        DoublyLL(int key, int value){
            this.key = key;
            this.value = value;
            prev = null;
            next = null;
        }
    }
    HashMap<Integer, DoublyLL > original_map;
    DoublyLL head;
    DoublyLL tail;
    int limit;
    public LRUCache(int capacity) {
        original_map = new HashMap<>();
        head = new DoublyLL(-1, -1);
        tail = new DoublyLL(-1, -1);
        head.next = tail;
        head.prev = null;
        tail.prev = head;
        tail.next = null;
        limit = capacity;

    }
    public void shiftToRecent(int key){
        DoublyLL temp = original_map.get(key);
        deleteNode(temp);
        insertBack(temp, tail);
    
    }

    public void deleteNode(DoublyLL temp){
        DoublyLL t1 = temp.next; 
        DoublyLL t2 = temp.prev;
        t2.next = t1;
        t1.prev = t2;
        temp.next = null;
        temp.prev = null; 
    }

    public void insertBack(DoublyLL nn, DoublyLL tail){
        DoublyLL temp = tail.prev;
        nn.next = tail;
        nn.prev = temp;
        temp.next = nn;
        tail.prev = nn; 
    }

    
    public int get(int key) {
        if(original_map.containsKey(key)){
            int val = original_map.get(key).value;
            shiftToRecent(key);
            return val;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(original_map.containsKey(key)){
            DoublyLL temp = original_map.get(key);
            temp.value = value;
            shiftToRecent(key);
        }else{
            if(limit <= 0){
                return;
            }
            if (limit==original_map.size()){
                DoublyLL temp = head.next;  
                deleteNode(temp);
                original_map.remove(temp.key);
            }
            DoublyLL nn = new DoublyLL(key, value);
            insertBack(nn, tail);
            original_map.put(key, nn);
    
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */