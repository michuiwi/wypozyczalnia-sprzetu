package pl.wypozyczalnia.aplikacja.reguly;

import pl.wypozyczalnia.aplikacja.NaruszonaRegulaWypozyczenia;

import java.time.Clock;
import java.time.LocalDate;

public class MaksymalneWyprzedzenie extends RegulaWniosku {

    public static final int MAKSYMALNE_WYPRZEDZENIE_DNI = 30;

    private final Clock zegar;

    public MaksymalneWyprzedzenie(Clock zegar) {
        this.zegar = zegar;
    }

    @Override
    protected void sprawdzRegule(WniosekOWypozyczenie wniosek) {
        LocalDate najpozniej = LocalDate.now(zegar).plusDays(MAKSYMALNE_WYPRZEDZENIE_DNI);
        if (wniosek.poczatek().isAfter(najpozniej)) {
            throw new NaruszonaRegulaWypozyczenia("Wypożyczenie można zaplanować najwyżej "
                    + MAKSYMALNE_WYPRZEDZENIE_DNI + " dni naprzód");
        }
    }
}
