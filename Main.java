import ExerciceArrayList.Employe;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        
        //For ExerciceFacture :
        FLocal L1 = new FLocal();
       ArrayList factlist = new ArrayList();
       L1.saisir();
       factlist.add(L1);
       L1.afficher();


    //For ExerciceArrayList :
        
    Employe e = new Employe();
    e.saisie();
    e.afficher();
    }
}
