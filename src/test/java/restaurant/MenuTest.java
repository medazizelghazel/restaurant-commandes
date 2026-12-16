package restaurant;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MenuTest {

    @Test void prixDunPlat() {
        assertEquals(12.5, new Plat("Pates", 12.5).prix(), 0.001);
    }

    @Test void prixDunMenuEstLaSommeDesComposants() {
        Menu menu = new Menu("Menu midi")
                .ajouter(new Plat("Salade", 6.0))
                .ajouter(new Plat("Poulet roti", 14.0));
        assertEquals(20.0, menu.prix(), 0.001);
    }

    @Test void unMenuPeutContenirUnMenu() {
        Menu complet = new Menu("Menu complet")
                .ajouter(new Plat("Soupe", 5.0))
                .ajouter(new Menu("Plat + dessert")
                        .ajouter(new Plat("Steak", 18.0))
                        .ajouter(new Plat("Tiramisu", 7.0)));
        assertEquals(30.0, complet.prix(), 0.001);
    }

    @Test void platSansNomRefuse() {
        assertThrows(IllegalArgumentException.class, () -> new Plat(" ", 5.0));
    }
}