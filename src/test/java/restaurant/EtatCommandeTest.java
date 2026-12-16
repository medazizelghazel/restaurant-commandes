package restaurant;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EtatCommandeTest {

    private Commande commande() {
        return new Commande.Builder(3).ajouter(new Plat("Steak", 18.0)).build();
    }

    @Test void etatInitialEstCreee() {
        assertEquals("creee", commande().etat().nom());
    }

    @Test void cycleNominalJusquAuPaiement() {
        Commande c = commande();
        c.preparer();
        c.servir();
        c.payer();
        assertEquals("payee", c.etat().nom());
    }

    @Test void payerAvantDavoirServiEstRefuse() {
        Commande c = commande();
        c.preparer();
        assertThrows(IllegalStateException.class, c::payer);
    }

    @Test void commandeAnnuleeNePeutPlusEtrePayee() {
        Commande c = commande();
        c.annuler();
        assertThrows(IllegalStateException.class, c::payer);
    }

    @Test void commandeServieNePeutPlusEtreAnnulee() {
        Commande c = commande();
        c.preparer();
        c.servir();
        assertThrows(IllegalStateException.class, c::annuler);
    }
}