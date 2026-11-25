package pl.wypozyczalnia.aplikacja.reguly;

import pl.wypozyczalnia.aplikacja.NaruszonaRegulaWypozyczenia;

import java.time.Clock;
import java.time.LocalDate;

public class PoczatekNieWPrzeszlosci extends RegulaWniosku {

    private final Clock zegar;

    public PoczatekNieWPrzeszlosci(Clock zegar) {
        this.zegar = zegar;
    }

    @Override
    protected void sprawdzRegule(WniosekOWypozyczenie wniosek) {
        if (wniosek.poczatek().isBefore(LocalDate.now(zegar))) {
            throw new NaruszonaRegulaWypozyczenia("Wypożyczenie nie może zaczynać się w przeszłości");
        }
    }
}
