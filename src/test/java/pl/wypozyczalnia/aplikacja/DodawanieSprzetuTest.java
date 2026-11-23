package pl.wypozyczalnia.aplikacja;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.sprzet.FabrykaSprzetu;
import pl.wypozyczalnia.domena.sprzet.KategoriaSprzetu;
import pl.wypozyczalnia.domena.sprzet.Sprzet;
import pl.wypozyczalnia.domena.wspolne.NieprawidloweDane;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;
import pl.wypozyczalnia.infrastruktura.RepozytoriumSprzetuWPamieci;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DodawanieSprzetuTest {

    private final RepozytoriumSprzetuWPamieci repozytorium = new RepozytoriumSprzetuWPamieci();
    private final DodawanieSprzetu dodawanie = new DodawanieSprzetu(repozytorium, new FabrykaSprzetu());

    @Test
    @DisplayName("Dodany sprzęt jest dostępny do wypożyczenia")
    void dodanySprzetJestDostepny() {
        Sprzet rower = dodawanie.dodaj(KategoriaSprzetu.ROWER, "Rower górski");
        Sprzet ebike = dodawanie.dodaj(KategoriaSprzetu.ROWER_ELEKTRYCZNY, "E-bike", Pieniadze.zl(150));

        assertEquals(List.of(rower, ebike), repozytorium.znajdzDostepne());
        assertEquals(Pieniadze.zl(150), ebike.stawkaDzienna());
    }

    @Test
    @DisplayName("Sprzęt z błędnymi danymi nie trafia do repozytorium")
    void bledneDaneSprzetu() {
        assertThrows(NieprawidloweDane.class, () -> dodawanie.dodaj(KategoriaSprzetu.ROWER, ""));
        assertEquals(0, repozytorium.wszystkie().size());
    }
}
