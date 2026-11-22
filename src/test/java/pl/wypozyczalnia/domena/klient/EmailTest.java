package pl.wypozyczalnia.domena.klient;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.wspolne.NieprawidloweDane;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EmailTest {

    @Test
    @DisplayName("Poprawny adres jest zapisywany małymi literami bez spacji")
    void poprawnyAdres() {
        assertEquals("jan.kowalski@poczta.pl", new Email("  Jan.Kowalski@Poczta.PL ").wartosc());
    }

    @Test
    @DisplayName("Adres bez małpy, bez domeny lub pusty jest odrzucany")
    void niepoprawneAdresy() {
        assertThrows(NieprawidloweDane.class, () -> new Email("jan.kowalski"));
        assertThrows(NieprawidloweDane.class, () -> new Email("jan@poczta"));
        assertThrows(NieprawidloweDane.class, () -> new Email(""));
        assertThrows(NieprawidloweDane.class, () -> new Email(null));
    }

    @Test
    @DisplayName("Identyfikator klienta nie może być pusty")
    void pustyIdentyfikatorKlienta() {
        assertThrows(NieprawidloweDane.class, () -> new KlientId("  "));
        assertEquals(new KlientId("K-1"), new KlientId("k-1"));
    }
}
