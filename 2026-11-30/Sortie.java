public class Sortie extends CaseTraversable{
    public final String background = "( )";
    @Override
    public String toString(){
        if(this.estLibre()){
            return this.background;
        }
        else{
            return this.getContenu().toString(this.background);
        }
    
    }
    public Sortie(int x, int y){
        super(x, y);
    }
    public Sortie(int x, int y, Entite e){
        super(x, y, e);
    }
}
