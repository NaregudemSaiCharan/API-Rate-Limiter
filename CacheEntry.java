public class CacheEntry<K, V> {
    K key;
    V value;
    long expiresatmillies;
    CacheEntry<K,V> prev = null;;
    CacheEntry<K,V> next = null;

    CacheEntry(K key,V value, long expiresatmillies){
        this.key = key;
        this.value = value;
        this.expiresatmillies  = expiresatmillies;
    }
}
public class DoublyLinkedList<K, V> {
    private final CacheEntry<K, V> head; // oldest 
    private final CacheEntry<K, V> tail; // newest 

    public DoublyLinkedList() {
        head = new CacheEntry<>(null, null, 0L);
        tail = new CacheEntry<>(null, null, 0L);
        head.next = tail;
        tail.prev = head;
    }

    public void addLast(CacheEntry<K, V> node) {
        CacheEntry<K, V> prevNode = tail.prev;
        prevNode.next = node;
        node.prev = prevNode;
        node.next = tail;
        tail.prev = node;
    }

    public void remove(CacheEntry<K, V> node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.prev = null;
        node.next = null;
    }

    public void moveToTail(CacheEntry<K, V> node) {
        remove(node);
        addLast(node);
    }

    public CacheEntry<K, V> removeFirst() {
        if (head.next == tail) {
            return null;
        }
        CacheEntry<K, V> oldest = head.next;
        remove(oldest);
        return oldest;
    }
}