package exercice2;

public class AllumerVentilateur implements Commande {
    private final Ventilateur ventilateur;

    public AllumerVentilateur(Ventilateur ventilateur) {
        this.ventilateur = ventilateur;
    }

    @Override
    public void executer() {
        ventilateur.allumer();
    }
}
