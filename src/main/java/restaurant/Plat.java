package restaurant;

public record Plat(String nom, double prix) implements ElementCarte {
    public Plat {
        if (nom == null || nom.isBlank())
            throw new IllegalArgumentException("nom obligatoire");
        if (prix < 0)
            throw new IllegalArgumentException("prix negatif");
    }
}