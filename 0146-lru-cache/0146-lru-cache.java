class LRUCache {
    class Node{
        int key;
        int val;
        Node prev;
        Node next;
        Node(int k,int v){
            this.key=k;
            this.val=v;

        }
    }
    private HashMap<Integer, Node> map;
    private int cap;
    private Node head;
    private Node tail;

    public LRUCache(int capacity) {
        this.map=new HashMap<>();
      
        this.cap=capacity;
            head=new Node(-1,-1);
            tail=new Node(-1,-1);
            head.next=tail;
            tail.prev=head;
        

        
    }
    public void remove(Node node){
        node.prev.next=node.next;
        node.next.prev=node.prev;
    }
    public void insertAfterHead(Node node){
        node.next=head.next;
        node.prev=head;
        head.next.prev=node;
        head.next=node;
        

    }
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }
        Node node=map.get(key);
        remove(node);
        insertAfterHead(node);
        return node.val;
    }
    
    public void put(int key, int value) {
     
        if(map.containsKey(key)){
            Node node=map.get(key);
            node.val=value;
            remove(node);
            insertAfterHead(node);
            return;
        }
        else{
            if(map.size()==cap){
                Node node=tail.prev;
                map.remove(node.key);
                remove(node);

            }
            Node node=new Node(key,value);
            map.put(key,node);
            insertAfterHead(node);
        }

        
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */