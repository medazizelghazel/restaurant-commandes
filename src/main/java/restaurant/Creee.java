package restaurant;

public class Creee implements EtatCommande {
    @Override public String nom() { return "creee"; }
    @Override public void preparer(Commande c) { c.changerEtat(new EnPreparation()); }
    @Override public void annuler(Commande c)  { c.changerEtat(new Annulee()); }
}