package pl.wypozyczalnia.domena.sprzet;

import pl.wypozyczalnia.domena.wspolne.Pieniadze;

/**
 * Kategoria sprzętu wraz z maksymalnym czasem, na jaki można go wypożyczyć,
 * prefiksem numeracji egzemplarzy i domyślną stawką dzienną.
 */
public enum KategoriaSprzetu {

    NARTY("Narty", 14, "NAR", 60),
    SNOWBOARD("Snowboard", 14, "SNB", 70),
    ROWER("Rower", 14, "ROW", 50),
    ROWER_ELEKTRYCZNY("Rower elektryczny", 7, "EBK", 120),
    KAJAK("Kajak", 3, "KAJ", 80);

    private final String nazwa;
    private final int maksymalnaLiczbaDni;
    private final String prefiks;
    private final Pieniadze domyslnaStawkaDzienna;

    KategoriaSprzetu(String nazwa, int maksymalnaLiczbaDni, String prefiks, long domyslnaStawkaDzienna) {
        this.nazwa = nazwa;
        this.maksymalnaLiczbaDni = maksymalnaLiczbaDni;
        this.prefiks = prefiks;
        this.domyslnaStawkaDzienna = Pieniadze.zl(domyslnaStawkaDzienna);
    }

    public String nazwa() {
        return nazwa;
    }

    public int maksymalnaLiczbaDni() {
        return maksymalnaLiczbaDni;
    }

    public String prefiks() {
        return prefiks;
    }

    public Pieniadze domyslnaStawkaDzienna() {
        return domyslnaStawkaDzienna;
    }
}
