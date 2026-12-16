package restaurant;

import java.time.LocalTime;

public class TarifFidelite implements PolitiqueTarif {
    @Override public double appliquer(double total, LocalTime heure) {
        return total * 0.90;
    }
}