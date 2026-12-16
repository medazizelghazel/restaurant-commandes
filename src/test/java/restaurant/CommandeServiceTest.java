package restaurant;

import org.junit.jupiter.api.Test;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CommandeServiceTest {

    private final List<String> messages = new ArrayList<>();
    private final Notificateur faux = messages::add;      // doublure en lambda

    private Commande commande() {
        return new Commande.Builder(5)
                .ajouter(new Plat("Steak", 18.0))
                .ajouter(new Plat("Tiramisu", 7.0))
                .build();                                  // total = 25.0
    }

    private CommandeService service(PolitiqueTarif t, LocalTime heure) {
        return new CommandeService(t, faux, () -> heure);
    }

    @Test void additionAppliqueLaPolitiqueDeTarif() {
        CommandeService s = service(new TarifHappyHour(), LocalTime.of(18, 0));
        assertEquals(20.0, s.addition(commande()), 0.001);
    }

    @Test void preparerNotifieLaCuisine() {
        CommandeService s = service(new TarifNormal(), LocalTime.of(12, 0));
        s.preparer(commande());
        assertEquals(List.of("Table 5 : en preparation"), messages);
    }

    @Test void payerRetourneLeMontantEtNotifie() {
        CommandeService s = service(new TarifFidelite(), LocalTime.of(12, 0));
        Commande c = commande();
        s.preparer(c);
        s.servir(c);
        assertEquals(22.5, s.payer(c), 0.001);
        assertTrue(messages.getLast().contains("payee"));
    }

    @Test void payerSansServirEstRefuseSansNotification() {
        CommandeService s = service(new TarifNormal(), LocalTime.of(12, 0));
        Commande c = commande();
        s.preparer(c);
        messages.clear();
        assertThrows(IllegalStateException.class, () -> s.payer(c));
        assertTrue(messages.isEmpty());
    }
}