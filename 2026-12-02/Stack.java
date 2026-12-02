public class Stack<T> {
    private Cell<T> chain;

    public Stack(){
        this.chain = null;
    }

    public boolean isEmpty(){
        return this.chain == null;
    }

    public void push(T elt){
        this.chain = new Cell<T>(elt, this.chain);
    }

    public T pop(){
        Cell<T> temp = this.chain;
        this.chain = temp.getNextCell();
        return temp.getElt();
    }

}
