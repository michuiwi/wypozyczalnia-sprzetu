package pl.wypozyczalnia.infrastruktura;

import pl.wypozyczalnia.domena.klient.Email;
import pl.wypozyczalnia.domena.klient.Klient;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.klient.RepozytoriumKlientow;
import pl.wypozyczalnia.domena.sprzet.SprzetId;

import java.util.Optional;

public class RepozytoriumKlientowWPamieci extends RepozytoriumWPamieci<Klient, KlientId>
        implements RepozytoriumKlientow {

    @Override
    public Optional<Klient> znajdzPoEmailu(Email email) {
        return wyszukajPierwszy(klient -> klient.email().equals(email));
    }

    @Override
    public Optional<Klient> znajdzWypozyczajacego(SprzetId sprzetId) {
        return wyszukajPierwszy(klient -> klient.aktywneWypozyczenia().stream()
                .anyMatch(w -> w.sprzetId().equals(sprzetId)));
    }
}
