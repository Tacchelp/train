public class Obstacle extends Entite{
    public Obstacle(){
        super(3);
    }
    public Obstacle(int resistance){
        super(resistance);
    }
    
    @Override
    public String toString(String background) {
        String result = "";
        if(this.resistance == 1){
            result = background.substring(0, 0) + "@" + background.substring(2, 2);
        } else if(this.resistance == 2){
            result = background.substring(0, 0) + "@@";
        } else {result = "@@@";}
        return result;
    }
}
