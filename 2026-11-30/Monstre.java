public class Monstre extends EntiteMobile {
    @Override
    public String toString(String  background){
        String centre;
        switch (this.direction) {
            case nord:
                centre = "M";
                break;
            case sud:
                centre = "W";
                break;
            case est:
                centre = "3";
                break;
            case ouest:
                centre = "E";
                break;
            default:
                centre = "?";
                break;
        }   
        return background.charAt(0) + centre + background.charAt(2);
    }
    public Monstre(Direction direction){
        super(3, direction);
    }
    public Monstre(int resistance, Direction direction){
        super(resistance, direction);
    }

    @Override
    public void action(Case courante, Case cible) {
        if (cible instanceof CaseTraversable && ((CaseTraversable) cible).estLibre()){
            ((CaseTraversable) cible).entre(this);
            ((CaseTraversable) courante).vide();
        }
        else if (cible instanceof CaseTraversable){
            Entite e = ((CaseTraversable)cible).getContenu();
            if (e instanceof Personnage || e instanceof Obstacle){
                e.resistance--;
                if (e.check()) ((CaseTraversable) cible).vide();
            }
            else changeDirect();
        }
        else changeDirect();
        
        
    }

}
