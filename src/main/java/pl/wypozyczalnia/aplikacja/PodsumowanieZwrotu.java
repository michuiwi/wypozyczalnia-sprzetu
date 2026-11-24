package pl.wypozyczalnia.aplikacja;

import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.sprzet.StatusSprzetu;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

public record PodsumowanieZwrotu(KlientId klientId, SprzetId sprzetId, Pieniadze kara,
                                 Pieniadze zadluzenieKlienta, StatusSprzetu statusSprzetu) {
}
