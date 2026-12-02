import java.util.ArrayList;

public class AssocTab<K extends Comparable<K>, V> implements Table<K, V>{
    private ArrayList<Association<K, V>> tab;

    public AssocTab(){
        this.tab = new ArrayList<>();
    }

    private int search(K k){
        return search(k, 0, this.tab.size() - 1);
    }
    
    private int search(K k, int l, int h){ // Foutre une dichotomique ici
        if (h <  l) return l;
        int mid = (h + l) / 2;
        int a   = this.tab.get(mid).getKey().compareTo(k);
        if(a == 0) return mid;
        else if (a < 0){
            return search(k, mid + 1, h);
        }
        else{
            return search(k, l, mid - 1);
        }
        
    }

    public void put(K key, V value){
        if(this.contains(key)){
            this.tab.get(search(key)).setValue(value);
        }else{
            this.tab.add(search(key), new Association<>(key, value));
        }

    }

    public boolean contains(K key){
        int p = search(key);
        return p < this.tab.size() && this.tab.get(p).getKey().equals(key);
    }

    public V get(K k){
        if(this.contains(k)){
            return this.tab.get(search(k)).getValue();
        } else throw new Error("k isnt in the Table.");
    }


}
