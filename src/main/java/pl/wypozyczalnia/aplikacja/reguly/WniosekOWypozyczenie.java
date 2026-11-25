package pl.wypozyczalnia.aplikacja.reguly;

import pl.wypozyczalnia.domena.sprzet.KategoriaSprzetu;

import java.time.LocalDate;

public record WniosekOWypozyczenie(LocalDate poczatek, int liczbaDni, KategoriaSprzetu kategoria) {
}
