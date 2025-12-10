public class HashMap<K, V> {
    int capacity = 12;
    double threshold = 0.75;
    private Node<K, V>[] table;
    private int size = 0;


    public HashMap(int c, double t){
        capacity = c;
        threshold = t;
        table = new Node[capacity];
    }

    public HashMap(int c){
        capacity = c;
        table = new Node[capacity];
    }

    public HashMap(){
        table = new Node[capacity];
    }


    public int indexOf(K key){
        int index =  key.hashCode() & capacity - 1;
        return index;
    }

    //#1
    public V put(K key, V value){

        V oldValue = null;

        int currentIndex = indexOf(key);
        Node<K,V> currentNode = table[currentIndex];

        if (currentNode == null){
            table[currentIndex] = new Node<K, V>(key, value);
            size++;
        }
        else{
            Node<K,V> prev = null;

            while(currentNode != null){
                if (currentNode.getKey().equals(key)){
                    oldValue = currentNode.getValue();
                    currentNode.setValue(value);
                    return oldValue;
                }
                prev = currentNode;
                currentNode = currentNode.getNextNode();
            }
            prev.setNextNode(new Node<K, V>(key, value));
            size++;


        }
        return oldValue;
    }

    public void resize(){
        capacity *= 2;
        Node<K, V>[] newTable = new Node[capacity];
        Node<K, V>[] oldTable = table;
        table = newTable;
        size = 0;

        for(int i = 0; i< oldTable.length; i++){
            Node<K,V> currentNode = oldTable[i];

            while(currentNode != null){
                put(currentNode.getKey(),currentNode.getValue());
                currentNode = currentNode.getNextNode();
            }
        }
    }

    //#2
    V get(K key){
        int currentIndex = indexOf(key);
        Node<K, V> head = table[currentIndex];
        while (head != null){
            if (head.getKey().equals(key)){
                return head.getValue();
            }
            head = head.getNextNode();
        }
        return null;
    }

    //#3
    V remove(K key) {
        int currentIndex = indexOf(key);
        Node<K, V> currentNode = table[currentIndex];
        Node<K, V> prev = null;
        while (currentNode != null) {
            if (currentNode.getKey().equals(key)) {
                V oldValue = currentNode.getValue();
                if (prev == null) {
                    table[currentIndex] = currentNode.getNextNode();
                } else {
                    prev.setNextNode(currentNode.getNextNode());
                }

                size--;
                return oldValue;
            }
            prev = currentNode;
            currentNode = currentNode.getNextNode();
        }
        return null;
    }


    boolean containsKey(K key){
        int currentIndex = indexOf(key);
        Node<K,V> currentNode = table[currentIndex];
        while (currentNode != null) {
            if(table[currentIndex] != null){
                return true;
            }
            currentNode = currentNode.getNextNode();
        }

        return false;
    }


    boolean containsValue(V value){
        for(int currentIndex = 0; currentIndex < table.length; currentIndex++){
            Node<K,V> currentNode = table[currentIndex];

            while(currentNode != null) {

                if (value == null) {
                    if (currentNode.getValue() == null) {
                        return true;
                    }
                } else {
                    if (currentNode.getValue().equals(value)) {
                        return true;
                    }
                }
                currentNode = currentNode.getNextNode();
            }
        }
        return false;
    }

    int size() {
        return size;
    }

    boolean isEmpty() {
        if (size == 0) {
            return true;
        }
        return false;
    }

    void clear(){
        for(int currentIndex = 0; currentIndex < table.length; currentIndex++){
            table[currentIndex] = null;
        }
        size = 0;
    }

    V getOrDefault(K key, V defaultValue){
        int currentIndex = indexOf(key);
        Node<K,V> currentNode = table[currentIndex];

        if( currentNode.getKey().equals(key) && !( table[currentIndex] == null)){
            return table[currentIndex].getValue();
        }

        return defaultValue;

    }

    V putIfAbsent(K key, V value){
        int currentIndex = indexOf(key);
        Node<K, V> currentNode = table[currentIndex];
        Node<K, V> newNode = new Node<>(key, value);

        if (currentNode == null) {
            table[currentIndex] = newNode;
            size++;
            return value;
        }
        else {
            while (currentNode != null) {
                if (currentNode.getKey().equals(key)) {
                    return currentNode.getValue();
                }
                if (currentNode.getNextNode() == null) {
                    break;
                }
                currentNode = currentNode.getNextNode();
            }
            currentNode.setNextNode(newNode);
            size++;
            return null;
        }
    }

    // TODO: write second half
    boolean remove(K key, V value) {
        int currentIndex = indexOf(key);
        Node<K, V> currentNode = table[currentIndex];

        //if empty
        if (currentNode == null) {
            return false;
        }

        //check head node
        if (currentNode.getKey().equals(key) && ((value == null && currentNode.getValue() == null) || (value != null && value.equals(currentNode.getValue())))) {

            table[currentIndex] = currentNode.getNextNode();
            size--;
            return true;
        }

        //walk chain
        while (currentNode.getNextNode() != null) {

            if (currentNode.getNextNode().getKey().equals(key) && currentNode.getNextNode().getValue().equals(value)) {

                // skips over next node
                currentNode.setNextNode(currentNode.getNextNode().getNextNode());
                size--;
                return true;
            }


            currentNode = currentNode.getNextNode();

        }
        return false;
    }



    V replace(K key, V value){
        int currentIndex = indexOf(key);
        Node<K,V> currentNode = table[currentIndex];

        while (currentNode != null){
            if (currentNode.getKey().equals(key)){
                V oldValue = currentNode.getValue();
                currentNode.setValue(value);
                return oldValue;
            }
            currentNode = currentNode.getNextNode();
        }
        return null;
    }

    boolean replace(K key, V oldValue, V newValue){
        int currentIndex = indexOf(key);
        Node<K,V> currentNode = table[currentIndex];

        while(currentNode != null){
            if(currentNode.getKey().equals(key)) {
                V currentValue = currentNode.getValue();

                if ((oldValue == null && currentValue == null) || (oldValue != null && oldValue.equals(currentValue))){
                    currentNode.setValue(newValue);
                    return true;
                }
                else {
                    return false;
                }
            }
            currentNode = currentNode.getNextNode();
        }

        return false;
    }


}
