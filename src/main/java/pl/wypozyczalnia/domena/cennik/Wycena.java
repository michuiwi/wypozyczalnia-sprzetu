package pl.wypozyczalnia.domena.cennik;

import pl.wypozyczalnia.domena.wspolne.Pieniadze;

public record Wycena(Pieniadze kwota, String zastosowanaPolityka) {
}
