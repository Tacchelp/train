import java.util.Random;;

public class Jeu {

    Terrain terrain;
    int sortis;

    public Jeu(String f) {
        this.terrain = new Terrain(f);
        this.sortis = 0;
    }

    public void tour() {
        Random rand = new Random();
        Case c;
        int lig, col;

        do {
            lig = rand.nextInt(terrain.getHauteur());
            col = rand.nextInt(terrain.getLargeur());
            c = terrain.getCase(lig, col);
        } while (!(c instanceof CaseTraversable) || !(((CaseTraversable) c).getContenu() instanceof EntiteMobile));

        EntiteMobile e = (EntiteMobile) ((CaseTraversable) c).getContenu();

        int cibleLig = lig;
        int cibleCol = col;
        switch (e.direction) { 
            case nord:  cibleLig--; break;
            case sud:   cibleLig++; break;
            case est:   cibleCol++; break;
            case ouest: cibleCol--; break;
        }

        Case cible = null;
        if (cibleLig >= 0 && cibleLig < terrain.getHauteur() && cibleCol >= 0 && cibleCol < terrain.getLargeur()) {
            cible = terrain.getCase(cibleLig, cibleCol);
        }

        if (c instanceof Sortie && e instanceof Personnage) {
            this.sortis++;
        }
        e.action(c, cible);
    }

    public static void main(String[] args) {
        Jeu j = new Jeu("laby1.txt");
        j.terrain.print();

        for (int i = 0; i < 50; i++) {
            j.tour();
            System.out.println("--- Tour " + (i + 1) + " (Sortis : " + j.sortis + ") ---");
            j.terrain.print();
        }
    }

}
