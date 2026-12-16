package restaurant;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CommandeBuilderTest {

    @Test void commandeValideCalculeLeTotal() {
        Commande c = new Commande.Builder(4)
                .ajouter(new Plat("Salade", 6.0))
                .ajouter(new Menu("Menu midi")
                        .ajouter(new Plat("Poulet", 14.0))
                        .ajouter(new Plat("Flan", 4.0)))
                .build();
        assertEquals(4, c.table());
        assertEquals(24.0, c.total(), 0.001);
    }

    @Test void commandeVideRefusee() {
        assertThrows(IllegalStateException.class,
                () -> new Commande.Builder(1).build());
    }

    @Test void tableInvalideRefusee() {
        assertThrows(IllegalStateException.class,
                () -> new Commande.Builder(0).ajouter(new Plat("Eau", 2.0)).build());
    }

    @Test void commandeLivreeEstImmuable() {
        Commande c = new Commande.Builder(2).ajouter(new Plat("Eau", 2.0)).build();
        assertThrows(UnsupportedOperationException.class,
                () -> c.lignes().add(new Plat("Cafe", 3.0)));
    }
}