public class Association<K, V> {
    private K k;
    private V v;

    public Association(K key, V value){
        this.v = value;
        this.k = key;
    }

    public K getKey(){
        return this.k;
    }
    public V getValue(){
        return this.v;
    }
    public void setValue(V value){
        this.v = value;
    }

}
