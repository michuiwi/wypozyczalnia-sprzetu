package pl.wypozyczalnia.domena.zdarzenia;

import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.sprzet.SprzetId;

public record SprzetZwrocony(KlientId klientId, SprzetId sprzetId, boolean uszkodzony)
        implements ZdarzenieDomenowe {

    @Override
    public String opis() {
        return "Klient " + klientId + " zwrócił " + sprzetId + (uszkodzony ? " (uszkodzony – do serwisu)" : "");
    }
}
