package pl.wypozyczalnia.domena.wspolne;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PieniadzeTest {

    @Test
    @DisplayName("Kwota jest zaokrąglana do groszy, więc 10 i 10.00 to te same pieniądze")
    void kwotaJestZaokraglanaDoGroszy() {
        assertEquals(Pieniadze.zl("10.00"), Pieniadze.zl(10));
        assertEquals(Pieniadze.zl("10.13"), Pieniadze.zl("10.125"));
    }

    @Test
    @DisplayName("Nie można utworzyć ujemnej kwoty")
    void ujemnaKwotaJestOdrzucana() {
        assertThrows(NieprawidlowaKwota.class, () -> Pieniadze.zl("-1"));
    }

    @Test
    @DisplayName("Niepoprawny zapis kwoty zgłasza wyjątek domenowy zamiast awarii")
    void niepoprawnyZapisKwoty() {
        assertThrows(NieprawidlowaKwota.class, () -> Pieniadze.zl("dziesięć"));
    }

    @Test
    @DisplayName("Kwotę można podać z przecinkiem")
    void kwotaZPrzecinkiem() {
        assertEquals(Pieniadze.zl("12.50"), Pieniadze.zl("12,5"));
    }

    @Test
    void dodawanieIMnozenie() {
        assertEquals(Pieniadze.zl(75), Pieniadze.zl(25).razy(2).dodaj(Pieniadze.zl(25)));
    }

    @Test
    void obliczanieProcentu() {
        assertEquals(Pieniadze.zl("37.50"), Pieniadze.zl(25).procent(150));
    }

    @Test
    @DisplayName("Odejmowanie nie może dać ujemnego wyniku")
    void odejmowanieWiekszejKwotyJestOdrzucane() {
        assertThrows(NieprawidlowaKwota.class, () -> Pieniadze.zl(10).odejmij(Pieniadze.zl(11)));
        assertTrue(Pieniadze.zl(10).odejmij(Pieniadze.zl(10)).czyZero());
    }
}
