package pl.wypozyczalnia.domena.cennik;

import pl.wypozyczalnia.domena.wspolne.Pieniadze;

public class RabatDlugoterminowy implements PolitykaCenowa {

    public static final int MINIMALNA_LICZBA_DNI = 7;
    public static final int RABAT_PROCENT = 15;

    @Override
    public String nazwa() {
        return "rabat długoterminowy " + RABAT_PROCENT + "%";
    }

    @Override
    public boolean czyDotyczy(KontekstCeny kontekst) {
        return kontekst.liczbaDni() >= MINIMALNA_LICZBA_DNI;
    }

    @Override
    public Pieniadze oblicz(KontekstCeny kontekst) {
        return kontekst.cenaBazowa().procent(100 - RABAT_PROCENT);
    }
}
