package exercice2;

public class AllumerLampe implements Commande {
    private final Lampe lampe;

    public AllumerLampe(Lampe lampe) {
        this.lampe = lampe;
    }

    @Override
    public void executer() {
        lampe.allumer();
    }
}
