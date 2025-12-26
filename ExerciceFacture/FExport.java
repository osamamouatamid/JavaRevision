public class FExport extends Facture{
    float tva;
    float dev;
    FExport(int num, int qte, float prix, float dev){
        super(num, qte, prix);
        this.tva = tva;
    }

    @Override
    public void afficher() {
    }
}
