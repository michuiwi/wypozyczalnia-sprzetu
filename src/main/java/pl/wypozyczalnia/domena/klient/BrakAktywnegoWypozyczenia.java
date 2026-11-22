package pl.wypozyczalnia.domena.klient;

import pl.wypozyczalnia.domena.wspolne.WyjatekDomenowy;

public class BrakAktywnegoWypozyczenia extends WyjatekDomenowy {

    public BrakAktywnegoWypozyczenia(String komunikat) {
        super(komunikat);
    }
}
