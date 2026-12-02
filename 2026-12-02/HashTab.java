import java.util.ArrayList;

public class HashTab<K, V> implements Table<K, V> {
    
    private ArrayList<Cell<Association<K, V>>> tab;
  

    public HashTab(){
        this.tab = new ArrayList<>();
        for(int i = 0; i<8; i++) this.tab.add(null);
    }

    public boolean contains(K k){
        Cell<Association<K, V>> c = this.tab.get(k.hashCode());
        while(c != null){
            if(c.getElt().getKey().equals(k)) return true;
        }
        return false;
    }

    public V get(K key){
        if(this.contains(key)){
            Cell<Association<K, V>> c = this.tab.get(key.hashCode() % this.tab.size());
            while(c.getElt().getKey() != key) c = c.getNextCell();
            return c.getElt().getValue();
        }else throw new Error("La clé n'est pas dans le tableau");
    }
    public void put(K key, V value){
        int slot = key.hashCode() % this.tab.size();
        Cell<Association<K, V>> c = new Cell<>(new Association<K,V>(key, value), this.tab.get(slot));
        this.tab.set(slot, c);
    }

}
