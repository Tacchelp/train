public class CaseOrdinaire extends CaseTraversable{    
    public final String background = "   ";
    public CaseOrdinaire(int x, int y){
        super(x, y);
    }
    public CaseOrdinaire(int x, int y, Entite e){
        super(x, y, e);
    }
    @Override
    public String toString(){
        if(this.estLibre()){
            return this.background;
        }
        else{
            return this.getContenu().toString(this.background);
        }
    }
}
