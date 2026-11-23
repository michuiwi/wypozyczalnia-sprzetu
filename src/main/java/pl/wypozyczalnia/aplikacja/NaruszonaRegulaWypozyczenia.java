package pl.wypozyczalnia.aplikacja;

import pl.wypozyczalnia.domena.wspolne.WyjatekDomenowy;

public class NaruszonaRegulaWypozyczenia extends WyjatekDomenowy {

    public NaruszonaRegulaWypozyczenia(String komunikat) {
        super(komunikat);
    }
}
