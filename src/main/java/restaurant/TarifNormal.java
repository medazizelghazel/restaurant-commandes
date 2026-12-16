package restaurant;

import java.time.LocalTime;

public class TarifNormal implements PolitiqueTarif {
    @Override public double appliquer(double total, LocalTime heure) {
        return total;
    }
}