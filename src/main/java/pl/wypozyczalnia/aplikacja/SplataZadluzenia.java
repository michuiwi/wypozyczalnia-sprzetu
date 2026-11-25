package pl.wypozyczalnia.aplikacja;

import pl.wypozyczalnia.domena.klient.Klient;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.klient.RepozytoriumKlientow;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

/**
 * Przypadek użycia: wpłata klienta na poczet kar za spóźnienia.
 */
public class SplataZadluzenia {

    private final RepozytoriumKlientow klienci;

    public SplataZadluzenia(RepozytoriumKlientow klienci) {
        this.klienci = klienci;
    }

    /**
     * @return zadłużenie pozostałe po wpłacie
     */
    public Pieniadze splac(KlientId klientId, Pieniadze kwota) {
        Klient klient = Wyszukiwanie.wymagaj(klienci, klientId, "klienta");
        klient.splac(kwota);
        klienci.zapisz(klient);
        return klient.zadluzenie();
    }
}
