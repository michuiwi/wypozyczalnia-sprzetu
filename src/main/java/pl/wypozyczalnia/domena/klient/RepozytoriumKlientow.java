package pl.wypozyczalnia.domena.klient;

import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.wspolne.Repozytorium;

import java.util.Optional;

public interface RepozytoriumKlientow extends Repozytorium<Klient, KlientId> {

    Optional<Klient> znajdzPoEmailu(Email email);

    /** Klient, który ma aktualnie wypożyczony wskazany sprzęt. */
    Optional<Klient> znajdzWypozyczajacego(SprzetId sprzetId);
}
