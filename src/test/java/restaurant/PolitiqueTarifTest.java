package restaurant;

import org.junit.jupiter.api.Test;
import java.time.LocalTime;
import static org.junit.jupiter.api.Assertions.*;

class PolitiqueTarifTest {

    @Test void tarifNormalNeChangeRien() {
        assertEquals(100.0,
                new TarifNormal().appliquer(100.0, LocalTime.of(12, 0)), 0.001);
    }

    @Test void happyHourReduitDe20PourCentDansLaPlage() {
        assertEquals(80.0,
                new TarifHappyHour().appliquer(100.0, LocalTime.of(18, 0)), 0.001);
    }

    @Test void happyHourSansEffetEnDehorsDeLaPlage() {
        assertEquals(100.0,
                new TarifHappyHour().appliquer(100.0, LocalTime.of(20, 0)), 0.001);
    }

    @Test void fideliteReduitDe10Pourcent() {
        assertEquals(90.0,
                new TarifFidelite().appliquer(100.0, LocalTime.of(12, 0)), 0.001);
    }

    @Test void nouvelleRegleSansToucherAuCodeExistant() {
        PolitiqueTarif noel = (total, heure) -> total * 0.5;   // lambda = nouvelle strategie
        assertEquals(50.0, noel.appliquer(100.0, LocalTime.of(12, 0)), 0.001);
    }
}