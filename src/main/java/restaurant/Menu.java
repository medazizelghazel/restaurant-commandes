package restaurant;

import java.util.ArrayList;
import java.util.List;

public class Menu implements ElementCarte {
    private final String nom;
    private final List<ElementCarte> composants = new ArrayList<>();

    public Menu(String nom) { this.nom = nom; }

    public Menu ajouter(ElementCarte e) {
        composants.add(e);
        return this;
    }

    public List<ElementCarte> composants() { return List.copyOf(composants); }

    @Override public String nom() { return nom; }

    @Override public double prix() {
        return composants.stream().mapToDouble(ElementCarte::prix).sum();
    }
}