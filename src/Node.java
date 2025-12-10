public class Node<K,V> {
    K key;
    V value;
    int hash;
    Node<K,V> nextNode;

    public Node(K k, V v){
        key = k;
        value = v;
        //Node newNode = new Node(key, value);

    }

    public K getKey() {
        return key;
    }

    public void setKey(K key) {
        this.key = key;
    }

    public V getValue() {
        return value;
    }

    public void setValue(V value) {
        this.value = value;
    }

    public int getHash() {
        return hash;
    }

    public void setHash(int hash) {
        this.hash = hash;
    }

    public Node<K, V> getNextNode() {
        return nextNode;
    }

    public void setNextNode(Node<K, V> nextNode) {
        this.nextNode = nextNode;
    }





}
