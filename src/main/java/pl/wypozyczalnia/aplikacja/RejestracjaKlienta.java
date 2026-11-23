package pl.wypozyczalnia.aplikacja;

import pl.wypozyczalnia.domena.klient.Email;
import pl.wypozyczalnia.domena.klient.Klient;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.klient.RepozytoriumKlientow;

/**
 * Przypadek użycia: rejestracja nowego klienta z unikalnym adresem e-mail.
 */
public class RejestracjaKlienta {

    private final RepozytoriumKlientow klienci;

    public RejestracjaKlienta(RepozytoriumKlientow klienci) {
        this.klienci = klienci;
    }

    public Klient zarejestruj(String imieNazwisko, String email) {
        Email adres = new Email(email);
        if (klienci.znajdzPoEmailu(adres).isPresent()) {
            throw new EmailJuzZajety(adres);
        }
        KlientId id = new KlientId("K-" + (klienci.wszystkie().size() + 1));
        Klient klient = new Klient(id, imieNazwisko, adres);
        klienci.zapisz(klient);
        return klient;
    }
}
