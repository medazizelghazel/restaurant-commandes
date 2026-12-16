package restaurant;

public interface EtatCommande {
    String nom();

    default void preparer(Commande c) { refuser("preparer"); }
    default void servir(Commande c)   { refuser("servir"); }
    default void payer(Commande c)    { refuser("payer"); }
    default void annuler(Commande c)  { refuser("annuler"); }

    private void refuser(String action) {
        throw new IllegalStateException(
                "Impossible de " + action + " une commande " + nom());
    }
}