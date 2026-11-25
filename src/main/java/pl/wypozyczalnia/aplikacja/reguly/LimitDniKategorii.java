package pl.wypozyczalnia.aplikacja.reguly;

import pl.wypozyczalnia.aplikacja.NaruszonaRegulaWypozyczenia;

public class LimitDniKategorii extends RegulaWniosku {

    @Override
    protected void sprawdzRegule(WniosekOWypozyczenie wniosek) {
        int limit = wniosek.kategoria().maksymalnaLiczbaDni();
        if (wniosek.liczbaDni() > limit) {
            throw new NaruszonaRegulaWypozyczenia("Sprzęt kategorii " + wniosek.kategoria().nazwa()
                    + " można wypożyczyć najwyżej na " + limit + " dni");
        }
    }
}
