package exercice2;

public class EteindreLampe implements Commande {
    private final Lampe lampe;

    public EteindreLampe(Lampe lampe) {
        this.lampe = lampe;
    }

    @Override
    public void executer() {
        lampe.eteindre();
    }
}