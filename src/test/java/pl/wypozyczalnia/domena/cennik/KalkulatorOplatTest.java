package pl.wypozyczalnia.domena.cennik;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

import static org.junit.jupiter.api.Assertions.assertEquals;

class KalkulatorOplatTest {

    private final KalkulatorOplat kalkulator = KalkulatorOplat.zDomyslnymiPolitykami();
    private final Pieniadze stawka = Pieniadze.zl(50);

    private Wycena wycen(int dni, long zakonczoneWypozyczenia) {
        return kalkulator.wycen(new KontekstCeny(stawka, dni, zakonczoneWypozyczenia));
    }

    @Test
    @DisplayName("Nowy klient płaci stawkę dzienną razy liczbę dni")
    void cenaStandardowa() {
        assertEquals(new Wycena(Pieniadze.zl(150), "cena standardowa"), wycen(3, 0));
    }

    @Test
    @DisplayName("Klient z co najmniej 5 zakończonymi wypożyczeniami dostaje 10% rabatu")
    void rabatDlaStalegoKlienta() {
        assertEquals(new Wycena(Pieniadze.zl(135), "rabat stałego klienta 10%"), wycen(3, 5));
    }

    @Test
    @DisplayName("Klient z 4 zakończonymi wypożyczeniami nie jest jeszcze stałym klientem")
    void brakRabatuPonizejProgu() {
        assertEquals(Pieniadze.zl(150), wycen(3, 4).kwota());
    }

    @Test
    @DisplayName("Wypożyczenie na co najmniej 7 dni dostaje 15% rabatu")
    void rabatDlugoterminowy() {
        assertEquals(new Wycena(Pieniadze.zl("297.50"), "rabat długoterminowy 15%"), wycen(7, 0));
    }

    @Test
    @DisplayName("Rabaty się nie sumują – stały klient przy długim wypożyczeniu dostaje 15%, a nie 25%")
    void stosowanyJestNajkorzystniejszyRabat() {
        assertEquals(Pieniadze.zl("340.00"), wycen(8, 10).kwota());
    }
}
