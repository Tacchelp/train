public abstract class Entite {
    public int resistance;

    public boolean check(){
        return resistance < 1;
    }

    public abstract String toString(String background);
    public Entite(int r){
        this.resistance = r;
    }
}
