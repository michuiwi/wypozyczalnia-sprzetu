package pl.wypozyczalnia.aplikacja;

import pl.wypozyczalnia.domena.klient.Email;
import pl.wypozyczalnia.domena.wspolne.WyjatekDomenowy;

public class EmailJuzZajety extends WyjatekDomenowy {

    public EmailJuzZajety(Email email) {
        super("Klient z adresem " + email + " jest już zarejestrowany");
    }
}
