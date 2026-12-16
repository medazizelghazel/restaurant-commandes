package restaurant;

public class EnPreparation implements EtatCommande {
    @Override public String nom() { return "en preparation"; }
    @Override public void servir(Commande c)  { c.changerEtat(new Servie()); }
    @Override public void annuler(Commande c) { c.changerEtat(new Annulee()); }
}