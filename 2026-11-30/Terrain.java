import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

public class Terrain {

    private int hauteur, largeur;
    private Case[][] carte;


    public int getHauteur(){
        return hauteur;
    }
    public int getLargeur(){
        return largeur;
    }

    public void print(){
        for(int i = 0; i < this.hauteur; i++){
            for(int j=0; j < this.largeur; j++){
                System.out.print(this.carte[i][j]);
            }
            System.out.print("\n");
        }
    }



    /* Initialisation d'un terrain à partir de la description donnée par
       un fichier texte. Format du fichier de description :
       - hauteur et largeur sur la première ligne
       - puis dessin du terrain (un caractère == une case) avec le codage
         suivant
         '#' pour un mur
         ' ' (espace) pour une case libre
         'o' pour une sortie
         '@' pour une case libre contenant un obstacle
         '^', 'v', '>', '<' pour une case libre contenant un personnage
         'm', 'w', '3', 'E' pour une case libre contenant un monstre
    */


    public Case getCase(int lig, int col){
        return carte[lig][col];
    }


    public Terrain(String file) {
        try {
            Scanner sc = new Scanner(new FileInputStream(file));
            this.hauteur = sc.nextInt();
            this.largeur = sc.nextInt();
            sc.nextLine();
            this.carte = new Case[hauteur][largeur];
            for (int l=0; l<hauteur; l++) {
                String line = sc.nextLine();
                for (int c=0; c<largeur; c++) {
                    Case cc;
                    Character ch = line.charAt(c);
                    switch (ch) {
                        case '#': cc = new CaseIntraversable(l, c); break;
                        case ' ': cc = new CaseOrdinaire(l, c); break;
                        case 'O': cc = new Sortie(l, c); break;
                        case '@': cc = new CaseOrdinaire(l, c, new Obstacle()); break;
                        case '^': case '>': case 'v': case '<':
                            cc = new CaseOrdinaire(l, c, new Personnage(Direction.ofChar(ch)));
                            break;
                        case 'M': case '3': case 'W': case 'E':
                            cc = new CaseOrdinaire(l, c, new Monstre(Direction.ofChar(ch)));
                            break;
                        default:  cc = null; break;
                    }
                    carte[l][c] = cc;
                }
            }
            sc.close();
        }
        catch (IOException e) { e.printStackTrace(); }
    }

}
