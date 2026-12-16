package restaurant;

import java.util.ArrayList;
import java.util.List;

public class Commande {
    private final int table;
    private final List<ElementCarte> lignes;

    private Commande(Builder b) {                 // constructeur PRIVE
        this.table = b.table;
        this.lignes = List.copyOf(b.lignes);      // copie immuable
    }

    public int table() { return table; }
    public List<ElementCarte> lignes() { return lignes; }

    public double total() {
        return lignes.stream().mapToDouble(ElementCarte::prix).sum();
    }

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