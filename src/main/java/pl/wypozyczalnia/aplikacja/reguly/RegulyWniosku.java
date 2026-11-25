package pl.wypozyczalnia.aplikacja.reguly;

import java.time.Clock;

public final class RegulyWniosku {

    private RegulyWniosku() {
    }

    /** Standardowy łańcuch reguł wypożyczalni. */
    public static RegulaWniosku standardowe(Clock zegar) {
        RegulaWniosku pierwsza = new PoczatekNieWPrzeszlosci(zegar);
        pierwsza.potem(new MaksymalneWyprzedzenie(zegar))
                .potem(new LimitDniKategorii());
        return pierwsza;
    }
}
