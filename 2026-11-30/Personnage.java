public class Personnage extends EntiteMobile {
    private static int nbSaved = 0;
    @Override
    public String toString(String  background){
        String centre;
        switch (this.direction) {
            case nord:
                centre = "^";
                break;
            case sud:
                centre = "v";
                break;
            case est:
                centre = ">";
                break;
            case ouest:
                centre = "<";
                break;
            default:
                centre = "?";
                break;
        }
        return background.charAt(0) + centre + background.charAt(2);
    }

    public Personnage(Direction direction){
        super(3, direction);
    }
    public Personnage(int resistance, Direction direction){
        super(resistance, direction);
    }


    @Override
    public void action(Case courante, Case cible){
        if(courante instanceof Sortie){
            ((Sortie)courante).vide();
            nbSaved++;
        }else{
            if (cible instanceof CaseTraversable){
                CaseTraversable a = (CaseTraversable) cible;
                if(cible.estLibre()){
                    a.entre(this);
                    ((CaseOrdinaire) courante).vide();
                }
                else{ 
                    if(a.getContenu() instanceof Obstacle){
                        a.getContenu().resistance--;
                        if(a.getContenu().check()){a.vide();}
                    }
                    else changeDirect();
            }
            }
            else changeDirect();
        }
    
    }

}
