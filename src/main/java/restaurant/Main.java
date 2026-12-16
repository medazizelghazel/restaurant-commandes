package restaurant;

import java.time.LocalTime;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // --- Assemblage : seul endroit avec les new d'implementations ---
        Map<String, PolitiqueTarif> tarifs = Map.of(
                "normal", new TarifNormal(),
                "happy", new TarifHappyHour(),
                "fidelite", new TarifFidelite());
        String choix = args.length > 0 ? args[0] : "normal";
        PolitiqueTarif tarif = tarifs.getOrDefault(choix, new TarifNormal());

        CommandeService service = new CommandeService(
                tarif, new NotificateurConsole(), LocalTime::now);

        // --- La carte (Composite) ---
        Menu menuMidi = new Menu("Menu midi")
                .ajouter(new Plat("Salade", 6.0))
                .ajouter(new Plat("Poulet roti", 14.0))
                .ajouter(new Plat("Flan", 4.0));

        // --- Une commande (Builder) ---
        Commande c = new Commande.Builder(7)
                .ajouter(menuMidi)
                .ajouter(new Plat("Eau", 2.0))
                .build();

        // --- Cycle de vie (State) + addition (Strategy) ---
        System.out.println("Tarif choisi : " + choix);
        System.out.println("Total brut : " + c.total() + " DT");
        service.preparer(c);
        service.servir(c);
        System.out.println("Addition : " + service.addition(c) + " DT");
        service.payer(c);
        System.out.println("Etat final : " + c.etat().nom());
    }
}