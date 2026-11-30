public class CaseIntraversable extends Case{
    @Override
    public boolean estLibre() {
        return false;
    }

    public CaseIntraversable(int x, int y){
        super(x, y);
    }
    @Override
    public String toString(){
        return "###";
    }
}


