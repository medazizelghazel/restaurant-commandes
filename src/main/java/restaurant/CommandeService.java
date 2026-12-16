package restaurant;

import java.time.LocalTime;
import java.util.function.Supplier;

public class CommandeService {
    private final PolitiqueTarif tarif;
    private final Notificateur notificateur;
    private final Supplier<LocalTime> horloge;    // injectee : testable

    public CommandeService(PolitiqueTarif tarif, Notificateur notificateur,
                           Supplier<LocalTime> horloge) {
        this.tarif = tarif;
        this.notificateur = notificateur;
        this.horloge = horloge;
    }

    public void preparer(Commande c) {
        c.preparer();
        notificateur.notifier("Table " + c.table() + " : en preparation");
    }

    public void servir(Commande c) {
        c.servir();
        notificateur.notifier("Table " + c.table() + " : servie");
    }

    public double addition(Commande c) {
        return tarif.appliquer(c.total(), horloge.get());
    }

    public double payer(Commande c) {
        c.payer();                       // lance une exception si interdit
        double montant = addition(c);
        notificateur.notifier("Table " + c.table() + " : payee, "
                + String.format("%.2f", montant) + " DT");
        return montant;
    }
}