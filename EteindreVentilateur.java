package exercice2;

public class EteindreVentilateur implements Commande {
    private final Ventilateur ventilateur;

    public EteindreVentilateur(Ventilateur ventilateur) {
        this.ventilateur = ventilateur;
    }

    @Override
    public void executer() {
        ventilateur.eteindre();
    }
}
