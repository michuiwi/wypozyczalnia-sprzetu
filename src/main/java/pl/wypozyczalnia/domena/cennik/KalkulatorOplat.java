package pl.wypozyczalnia.domena.cennik;

import pl.wypozyczalnia.domena.wspolne.Pieniadze;

/**
 * Oblicza opłatę za wypożyczenie na podstawie stawki dziennej i liczby dni.
 * Rabaty się nie sumują – klient dostaje najkorzystniejszy z nich.
 */
public class KalkulatorOplat {

    public static final int PROG_STALEGO_KLIENTA = 5;
    public static final int RABAT_STALEGO_KLIENTA_PROCENT = 10;
    public static final int PROG_WYPOZYCZENIA_DLUGOTERMINOWEGO = 7;
    public static final int RABAT_DLUGOTERMINOWY_PROCENT = 15;

    public Pieniadze oblicz(Pieniadze stawkaDzienna, int liczbaDni, long zakonczoneWypozyczeniaKlienta) {
        Pieniadze cena = stawkaDzienna.razy(liczbaDni);
        Pieniadze najnizsza = cena;
        if (zakonczoneWypozyczeniaKlienta >= PROG_STALEGO_KLIENTA) {
            Pieniadze zRabatem = cena.procent(100 - RABAT_STALEGO_KLIENTA_PROCENT);
            if (najnizsza.czyWiekszeNiz(zRabatem)) {
                najnizsza = zRabatem;
            }
        }
        if (liczbaDni >= PROG_WYPOZYCZENIA_DLUGOTERMINOWEGO) {
            Pieniadze zRabatem = cena.procent(100 - RABAT_DLUGOTERMINOWY_PROCENT);
            if (najnizsza.czyWiekszeNiz(zRabatem)) {
                najnizsza = zRabatem;
            }
        }
        return najnizsza;
    }
}
