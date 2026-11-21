package pl.wypozyczalnia.domena.klient;

import pl.wypozyczalnia.domena.wspolne.WyjatekDomenowy;

public class NieprawidlowyOkres extends WyjatekDomenowy {

    public NieprawidlowyOkres(String komunikat) {
        super(komunikat);
    }
}
