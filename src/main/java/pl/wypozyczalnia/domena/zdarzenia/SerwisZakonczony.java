package pl.wypozyczalnia.domena.zdarzenia;

import pl.wypozyczalnia.domena.sprzet.SprzetId;

public record SerwisZakonczony(SprzetId sprzetId) implements ZdarzenieDomenowe {

    @Override
    public String opis() {
        return "Sprzęt " + sprzetId + " wrócił z serwisu";
    }
}
