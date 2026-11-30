
import java.util.Random;

public abstract class EntiteMobile extends Entite{
    protected Direction direction;

    public EntiteMobile(int resistance, Direction direction){
        super(resistance);
        
        this.direction = direction;
    }
    public void changeDirect(){
        Random rand = new Random();
        int n = rand.nextInt(4);
        switch (n) {
            case 0:
                this.direction = Direction.nord;
                break;
            case 1:
                this.direction = Direction.est;
                break;
            case 2:
                this.direction = Direction.ouest;
                break;
            case 3:
                this.direction = Direction.sud;
                break;
            default:
                this.direction = Direction.nord;
                break;
        }
    }
    public abstract void action(Case courante, Case cible);

}
