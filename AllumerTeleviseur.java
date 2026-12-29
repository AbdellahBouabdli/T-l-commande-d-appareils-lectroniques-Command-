package exercice2;

public class AllumerTeleviseur implements Commande {
    private final Televiseur televiseur;

    public AllumerTeleviseur(Televiseur televiseur) {
        this.televiseur = televiseur;
    }

    @Override
    public void executer() {
        televiseur.allumer();
    }
}
