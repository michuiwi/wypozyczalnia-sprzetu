package pl.wypozyczalnia.aplikacja;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.klient.Klient;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.wspolne.NieprawidloweDane;
import pl.wypozyczalnia.infrastruktura.RepozytoriumKlientowWPamieci;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RejestracjaKlientaTest {

    private final RepozytoriumKlientowWPamieci klienci = new RepozytoriumKlientowWPamieci();
    private final RejestracjaKlienta rejestracja = new RejestracjaKlienta(klienci);

    @Test
    @DisplayName("Zarejestrowany klient dostaje kolejny identyfikator i trafia do repozytorium")
    void rejestracjaNowegoKlienta() {
        rejestracja.zarejestruj("Jan Kowalski", "jan@poczta.pl");
        Klient ola = rejestracja.zarejestruj("Ola Nowak", "ola@poczta.pl");

        assertEquals(new KlientId("K-2"), ola.id());
        assertEquals(Optional.of(ola), klienci.znajdz(new KlientId("K-2")));
    }

    @Test
    @DisplayName("Nie można zarejestrować dwóch klientów z tym samym adresem e-mail")
    void zajetyEmail() {
        rejestracja.zarejestruj("Jan Kowalski", "jan@poczta.pl");

        assertThrows(EmailJuzZajety.class, () -> rejestracja.zarejestruj("Jan K.", "JAN@poczta.pl"));
        assertEquals(1, klienci.wszystkie().size());
    }

    @Test
    @DisplayName("Błędne dane nie tworzą klienta")
    void bledneDane() {
        assertThrows(NieprawidloweDane.class, () -> rejestracja.zarejestruj("Jan", "zly-adres"));
        assertThrows(NieprawidloweDane.class, () -> rejestracja.zarejestruj(" ", "jan@poczta.pl"));
        assertEquals(0, klienci.wszystkie().size());
    }
}
