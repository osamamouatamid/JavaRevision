import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Scanner;

public class Facture {
    int num;
    int qte;
    float prix;
    Scanner scanner = new Scanner(System.in);
    Facture(int num, int qte, float prix){
        this.num = num;
        this.qte = qte;
        this.prix = prix;
    }

    public void afficher(){

        System.out.println("numero " + num + " quantite : " + qte + " prix : "+ prix);
    }
    public void saisir(){
        try{
            System.out.println("Saisir numero : ");
            this.num = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Saisir Quantity : ");
            this.qte = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Saisir prix : ");
            this.prix = scanner.nextInt();
            scanner.nextLine();


        }
        catch(Exception e){
            System.err.println(e);
        }
    }

    public float calculer(){
        return 0;
    }


}
