package pl.wypozyczalnia.domena.klient;

import pl.wypozyczalnia.domena.wspolne.WyjatekDomenowy;

public class PrzekroczonyLimitWypozyczen extends WyjatekDomenowy {

    public PrzekroczonyLimitWypozyczen(String komunikat) {
        super(komunikat);
    }
}
