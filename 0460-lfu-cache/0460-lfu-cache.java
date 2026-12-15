import java.util.*;
class LFUCache {
    class Node{
        int key;
        int value;
        int freq;
        Node next;
        Node prev;
        Node(int key , int value){
            this.key = key;
            this.value = value;
            this.freq = 1;
        }
    }
    class DoublyLL{
        Node head;
        Node tail;
        int size;

        DoublyLL(){
            head = new Node(-1, -1);
            tail = new Node(-1, -1);
            head.next = tail;
            tail.prev = head;
            size=0;
        }

        public void insertback(Node n){
            Node temp = tail.prev;
            temp.next = n; 
            n.prev = temp;
            n.next = tail;
            tail.prev = n;  
            size++;
        }
        
        public void deleteNode(Node node){
            Node n = node.next  ;
            Node p = node.prev;
            p.next = n;
            n.prev = p;
            size--;
        }

        public Node removeLRU(){
            if(size==0){
                return null;
            }
            Node temp = head.next;
            deleteNode(temp);
            return temp;
        }

        boolean isEmpty(){
            return size==0;
        }
    }

    int minFreq;
    int capacity;
    HashMap<Integer,DoublyLL> freqMap;
    HashMap<Integer, Node> keyMap;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.minFreq = 0;
        freqMap = new HashMap<>();
        keyMap = new HashMap<>();
    }
    public void updateFrequency(Node n){
        int oldfreq = n.freq;
        DoublyLL oldList = freqMap.get(oldfreq);
        oldList.deleteNode(n);
        if(oldList.isEmpty()){
            freqMap.remove(oldfreq);
            if (minFreq == oldfreq) {
                minFreq++;
            }
        }

        n.freq++;

        if(!freqMap.containsKey(n.freq)){
            freqMap.put(n.freq, new DoublyLL());
        }

        DoublyLL newList = freqMap.get(n.freq);
        newList.insertback(n);
    }
    
    public int get(int key) {
        if (!keyMap.containsKey(key)) {
            return -1;
        }
        Node node = keyMap.get(key);
        updateFrequency(node);
        return node.value;
    }
    public void put(int key, int value) {
        if (capacity == 0) {
            return;
        }

        if(keyMap.containsKey(key)){
            Node n = keyMap.get(key) ;
            n.value = value;
            updateFrequency(n);
            return;
        }else{
            if(keyMap.size() == capacity){
                DoublyLL dll = freqMap.get(minFreq);
                Node remove = dll.removeLRU();
                keyMap.remove(remove.key);
                if(dll.isEmpty()){
                    freqMap.remove(minFreq);
                }
            }
            Node nn = new Node(key, value);
            keyMap.put(key, nn);
            minFreq = 1;
            if(!freqMap.containsKey(1)){
                freqMap.put(1, new DoublyLL());
            }
            freqMap.get(1).insertback(nn);
        }
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */