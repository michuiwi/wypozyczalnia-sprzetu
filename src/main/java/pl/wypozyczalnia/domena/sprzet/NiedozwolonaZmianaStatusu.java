package pl.wypozyczalnia.domena.sprzet;

import pl.wypozyczalnia.domena.wspolne.WyjatekDomenowy;

public class NiedozwolonaZmianaStatusu extends WyjatekDomenowy {

    public NiedozwolonaZmianaStatusu(String komunikat) {
        super(komunikat);
    }
}
