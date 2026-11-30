public class CaseTraversable extends Case{
    private Entite contenu;

    public Entite getContenu(){
        return contenu;
    }
    public void vide(){
        this.contenu = null;
    }
    public void entre(Entite e){
        this.contenu = e;
    }
    @Override
    public boolean estLibre(){
        return (this.contenu == null);
    }
    public CaseTraversable(int x, int y){
        super(x, y);
    }
    public CaseTraversable(int x, int y, Entite e){
        this(x, y);
        this.contenu = e;
    }


    
}
