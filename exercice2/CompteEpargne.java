package exercice2;

public class CompteEpargne extends CompteBancaire {
    private double tauxInteret;

    public CompteEpargne(String numero, String titulaire, double solde, double taux) {
        super(numero, titulaire, solde);
        this.tauxInteret = taux;
    }

    public void genererInterets() {
        solde += solde * tauxInteret;
    }
}
