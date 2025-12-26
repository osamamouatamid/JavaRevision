import java.util.Scanner;

public class FLocal extends Facture{
  Scanner scanner = new Scanner(System.in);
    float tva;
    FLocal(){
        super(0,0,0);
    };
    FLocal(int num, int qte, float prix, float tva){
        super(num, qte, prix);
        this.tva = tva;
    }



    @Override
    public void afficher() {

    
        System.out.println("numero " + num + " quantite : " + qte + " prix : "+ prix+ " montant: "+calculer());
    }

    @Override
    public void saisir(){
        try {
            super.saisir();
            System.out.println("Saisir tva : ");
            this.tva = scanner.nextInt();
        }
        catch (Exception e){
            System.err.println(e);
        }
    }

    public float calculer(){
        float montanttva = (prix * qte) + (prix *tva/100);
       return montanttva;
    }
}
