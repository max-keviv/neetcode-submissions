class MyHashMap {

    class Node<K,V> {
        K key;
        V value;
        Node next;
        public Node(K key, V value){
            this.key = key;
            this.value = value;
        }
    }

    private static final Object PRESENT = new Object();
    private static int size = 16;
    private static int length = 0;
    private static Node<Integer,Integer> hashTable[] = new Node[size];
    private static double loadFactor = 0.75;

    public MyHashMap() {
        
    }
    public void resize(){
        int newSize = size*2;
        Node<Integer,Integer> newHashTable[] = new Node[newSize];
        for(int i=0;i<size;i++)
        {
            Node<Integer,Integer> node = hashTable[i];
            while(node != null)
            {
                Node<Integer,Integer> newNode = new Node<Integer,Integer>(node.key,node.value);
                int newHashKey = node.key%newSize;
                if(newHashTable[newHashKey] == null)
                {
                    newHashTable[newHashKey] = newNode;
                }
                else{
                    Node<Integer,Integer> curr = newHashTable[newHashKey];
                    while(curr.next != null)
                    {
                        curr = node.next;
                    }
                    curr.next = newNode;
                }
                node = node.next;
            }
        }
        hashTable = newHashTable;
        size = newSize;
    }
    public void put(int key, int value) {
        int hashKey = key%size;
        if(hashTable[hashKey] == null)
        {
           Node<Integer,Integer> newNode = new Node<Integer,Integer>(key,value);
           hashTable[hashKey] = newNode;
           return;
        }
        else{
            Node<Integer,Integer> node = hashTable[hashKey];
            Node<Integer,Integer> prev = null;
            while(node != null)
            {
                if(node.key == key){
                    node.value = value;
                    return;
                }
                prev = node;
                node = node.next;
            }
           Node<Integer,Integer> newNode = new Node<Integer,Integer>(key,value);
           prev.next = newNode;
        }
        length++;
        if(length >= (int)((double)size*loadFactor)){
            resize();
        }
    }
    
    public int get(int key) {
        int hashKey = key%size;
        if(hashTable[hashKey] == null) return -1;
        Node<Integer,Integer> node = hashTable[hashKey];
        while(node != null)
            {
                if(node.key == key){
                    return node.value;
                }
                node = node.next;
            }
        return -1;
    }
    
    public void remove(int key) {
        int hashKey = key%size;
        if(hashTable[hashKey] == null) return;
        Node<Integer,Integer> node = hashTable[hashKey];
        Node<Integer,Integer> prev = null;
        while(node != null)
            {
                if(node.key == key){
                    if(prev == null) hashTable[hashKey] = node.next;
                    else prev.next = node.next;
                    return;
                }
                prev = node;
                node = node.next;
            }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */