package restaurant;

import java.time.LocalTime;

public class TarifHappyHour implements PolitiqueTarif {
    private static final LocalTime DEBUT = LocalTime.of(17, 0);
    private static final LocalTime FIN = LocalTime.of(19, 0);

    @Override public double appliquer(double total, LocalTime heure) {
        boolean happy = !heure.isBefore(DEBUT) && heure.isBefore(FIN);
        return happy ? total * 0.80 : total;
    }
}