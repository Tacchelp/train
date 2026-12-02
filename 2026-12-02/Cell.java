public class Cell<T>{
    private T elt;
    private Cell<T> nextCell;

    public Cell(T elt, Cell<T> next){
        this.elt = elt;
        this.nextCell = next;
    }

    public T getElt(){
        return this.elt;
    }

    public Cell<T> getNextCell(){
        return this.nextCell;
    }

    public void setNextCell(Cell<T> next){
        this.nextCell = next;
    }

}