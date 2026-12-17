public class CacheEntry<K, V> {
    K key;
    V value;
    long expiresatmillies;
    CacheEntry<K,V> prev;
    CacheEntry<K,V> next;

    CacheEntry(K key,V value, long expiresatmillies){
        this.key = key;
        this.value = value;
        this.expiresatmillies  = expiresatmillies;
    }
}