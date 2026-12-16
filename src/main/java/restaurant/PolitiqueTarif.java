package restaurant;

import java.time.LocalTime;

public interface PolitiqueTarif {
    double appliquer(double total, LocalTime heure);
}