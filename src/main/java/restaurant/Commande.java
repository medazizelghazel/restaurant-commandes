package restaurant;

import java.util.ArrayList;
import java.util.List;

public class Commande {
    private final int table;
    private final List<ElementCarte> lignes;
    private EtatCommande etat = new Creee();

    private Commande(Builder b) {
        this.table = b.table;
        this.lignes = List.copyOf(b.lignes);
    }

    public int table() { return table; }
    public List<ElementCarte> lignes() { return lignes; }
    public EtatCommande etat() { return etat; }

    public double total() {
        return lignes.stream().mapToDouble(ElementCarte::prix).sum();
    }

    // Les actions sont deleguees a l'etat courant
    public void preparer() { etat.preparer(this); }
    public void servir()   { etat.servir(this); }
    public void payer()    { etat.payer(this); }
    public void annuler()  { etat.annuler(this); }

    void changerEtat(EtatCommande nouvelEtat) { this.etat = nouvelEtat; }

    public static class Builder {
        private final int table;
        private final List<ElementCarte> lignes = new ArrayList<>();

        public Builder(int table) { this.table = table; }

        public Builder ajouter(ElementCarte e) {
            lignes.add(e);
            return this;
        }

        public Commande build() {
            if (table <= 0)
                throw new IllegalStateException("table invalide : " + table);
            if (lignes.isEmpty())
                throw new IllegalStateException("commande vide");
            return new Commande(this);
        }
    }
}