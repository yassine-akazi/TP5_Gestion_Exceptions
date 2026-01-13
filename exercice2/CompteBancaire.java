package exercice2;

public class CompteBancaire {
    protected String numero;
    protected double solde;
    protected String titulaire;

    public CompteBancaire(String numero, String titulaire, double solde) {
        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = solde;
    }

    public void deposer(double montant) {
        solde += montant;
    }

    public void retirer(double montant) throws FondsInsuffisantsException {
        if (solde < montant)
            throw new FondsInsuffisantsException("Solde insuffisant !");
        solde -= montant;
    }

    public void afficherSolde() {
        System.out.println("Compte " + numero + " | Solde : " + solde);
    }

    public String getNumero() {
        return numero;
    }
}
