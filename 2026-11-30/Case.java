public abstract class Case{
    private final int lig;
    private final int col;

    public abstract boolean estLibre();

    public Case(int lig, int col){
        this.lig = lig;
        this.col = col;
    }

    public int getLig(){
        return this.lig;
    }
    public int getCol(){
        return this.col;
    }

}   