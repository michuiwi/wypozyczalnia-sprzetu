package pl.wypozyczalnia.infrastruktura;

import pl.wypozyczalnia.domena.sprzet.RepozytoriumSprzetu;
import pl.wypozyczalnia.domena.sprzet.Sprzet;
import pl.wypozyczalnia.domena.sprzet.SprzetId;

import java.util.List;

public class RepozytoriumSprzetuWPamieci extends RepozytoriumWPamieci<Sprzet, SprzetId>
        implements RepozytoriumSprzetu {

    @Override
    public List<Sprzet> znajdzDostepne() {
        return wyszukaj(Sprzet::czyDostepny);
    }
}
