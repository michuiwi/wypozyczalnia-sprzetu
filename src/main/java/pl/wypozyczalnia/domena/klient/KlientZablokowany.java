package pl.wypozyczalnia.domena.klient;

import pl.wypozyczalnia.domena.wspolne.WyjatekDomenowy;

public class KlientZablokowany extends WyjatekDomenowy {

    public KlientZablokowany(String komunikat) {
        super(komunikat);
    }
}
