package ExerciceStage;

class Stagiaire extends Etudiant implements Employe {
    private double notePFE;
    private double salaireForfaitaire;

    public Stagiaire(String nom, double moyenne, double salaire) {
        super(nom, moyenne);
        this.salaireForfaitaire = salaire;
    }

    public void setNotePFE(double note) {
        this.notePFE = note;
    }

    @Override
    public double calculerSalaire() {
        return this.salaireForfaitaire;
    }

    public void afficherDetails() {
        System.out.println("Stagiaire : " + nom +
                " | Moyenne : " + moyenneGenerale +
                " | Salaire : " + calculerSalaire() +
                " | Note PFE : " + notePFE);
    }
}