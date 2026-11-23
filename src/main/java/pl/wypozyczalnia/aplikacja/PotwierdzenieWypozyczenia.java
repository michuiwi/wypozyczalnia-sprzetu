package pl.wypozyczalnia.aplikacja;

import pl.wypozyczalnia.domena.cennik.Wycena;
import pl.wypozyczalnia.domena.klient.OkresWypozyczenia;
import pl.wypozyczalnia.domena.klient.WypozyczenieId;
import pl.wypozyczalnia.domena.sprzet.SprzetId;

public record PotwierdzenieWypozyczenia(WypozyczenieId id, SprzetId sprzetId,
                                        OkresWypozyczenia okres, Wycena wycena) {
}
