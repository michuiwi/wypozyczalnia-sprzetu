package pl.wypozyczalnia.domena.cennik;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

import static org.junit.jupiter.api.Assertions.assertEquals;

class KalkulatorOplatTest {

    private final KalkulatorOplat kalkulator = new KalkulatorOplat();
    private final Pieniadze stawka = Pieniadze.zl(50);

    @Test
    @DisplayName("Nowy klient płaci stawkę dzienną razy liczbę dni")
    void cenaStandardowa() {
        assertEquals(Pieniadze.zl(150), kalkulator.oblicz(stawka, 3, 0));
    }

    @Test
    @DisplayName("Klient z co najmniej 5 zakończonymi wypożyczeniami dostaje 10% rabatu")
    void rabatDlaStalegoKlienta() {
        assertEquals(Pieniadze.zl(135), kalkulator.oblicz(stawka, 3, 5));
    }

    @Test
    @DisplayName("Klient z 4 zakończonymi wypożyczeniami nie jest jeszcze stałym klientem")
    void brakRabatuPonizejProgu() {
        assertEquals(Pieniadze.zl(150), kalkulator.oblicz(stawka, 3, 4));
    }

    @Test
    @DisplayName("Wypożyczenie na co najmniej 7 dni dostaje 15% rabatu")
    void rabatDlugoterminowy() {
        assertEquals(Pieniadze.zl("297.50"), kalkulator.oblicz(stawka, 7, 0));
    }

    @Test
    @DisplayName("Rabaty się nie sumują – stały klient przy długim wypożyczeniu dostaje 15%, a nie 25%")
    void stosowanyJestNajkorzystniejszyRabat() {
        assertEquals(Pieniadze.zl("340.00"), kalkulator.oblicz(stawka, 8, 10));
    }
}
