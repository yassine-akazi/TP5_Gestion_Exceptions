package exercice2;

import java.util.ArrayList;

public class Main {
    static ArrayList<CompteBancaire> comptes = new ArrayList<>();

    public static CompteBancaire chercherCompte(String numero) throws CompteInexistantException {
        for (CompteBancaire c : comptes) {
            if (c.getNumero().equals(numero))
                return c;
        }
        throw new CompteInexistantException("Compte introuvable : " + numero);
    }

    public static void main(String[] args) {
        try {
            CompteCourant c1 = new CompteCourant("C001", "Yassine", 1000, 500);
            CompteEpargne c2 = new CompteEpargne("E001", "Ali", 2000, 0.05);

            comptes.add(c1);
            comptes.add(c2);

            c1.retirer(1300);
            c1.afficherSolde();

            c2.genererInterets();
            c2.afficherSolde();

            CompteBancaire source = chercherCompte("C001");
            CompteBancaire dest = chercherCompte("E001");

            source.retirer(200);
            dest.deposer(200);

        } catch (FondsInsuffisantsException | CompteInexistantException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
