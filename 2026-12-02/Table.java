public interface Table<K, V> {
    void put(K k, V v);
    boolean contains(K k);
    V get(K k);
}
