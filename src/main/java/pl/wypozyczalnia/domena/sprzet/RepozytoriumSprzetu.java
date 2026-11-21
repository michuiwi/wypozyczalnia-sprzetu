package pl.wypozyczalnia.domena.sprzet;

import pl.wypozyczalnia.domena.wspolne.Repozytorium;

import java.util.List;

public interface RepozytoriumSprzetu extends Repozytorium<Sprzet, SprzetId> {

    List<Sprzet> znajdzDostepne();
}
