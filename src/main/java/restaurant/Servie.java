package restaurant;

public class Servie implements EtatCommande {
    @Override public String nom() { return "servie"; }
    @Override public void payer(Commande c) { c.changerEtat(new Payee()); }
}