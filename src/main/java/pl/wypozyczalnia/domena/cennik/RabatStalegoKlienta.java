package pl.wypozyczalnia.domena.cennik;

import pl.wypozyczalnia.domena.wspolne.Pieniadze;

public class RabatStalegoKlienta implements PolitykaCenowa {

    public static final int PROG_ZAKONCZONYCH_WYPOZYCZEN = 5;
    public static final int RABAT_PROCENT = 10;

    @Override
    public String nazwa() {
        return "rabat stałego klienta " + RABAT_PROCENT + "%";
    }

    @Override
    public boolean czyDotyczy(KontekstCeny kontekst) {
        return kontekst.zakonczoneWypozyczeniaKlienta() >= PROG_ZAKONCZONYCH_WYPOZYCZEN;
    }

    @Override
    public Pieniadze oblicz(KontekstCeny kontekst) {
        return kontekst.cenaBazowa().procent(100 - RABAT_PROCENT);
    }
}
