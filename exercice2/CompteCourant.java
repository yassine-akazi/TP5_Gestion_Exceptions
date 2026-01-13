package exercice2;

public class CompteCourant extends CompteBancaire {
    private double decouvertAutorise;

    public CompteCourant(String numero, String titulaire, double solde, double decouvert) {
        super(numero, titulaire, solde);
        this.decouvertAutorise = decouvert;
    }

    @Override
    public void retirer(double montant) throws FondsInsuffisantsException {
        if (solde + decouvertAutorise < montant)
            throw new FondsInsuffisantsException("Découvert dépassé !");
        solde -= montant;
    }
}
