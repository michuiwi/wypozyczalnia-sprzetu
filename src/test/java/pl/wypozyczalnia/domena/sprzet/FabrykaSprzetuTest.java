package pl.wypozyczalnia.domena.sprzet;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.wspolne.NieprawidloweDane;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FabrykaSprzetuTest {

    private final FabrykaSprzetu fabryka = new FabrykaSprzetu();

    @Test
    @DisplayName("Egzemplarze są numerowane osobno w każdej kategorii")
    void numeracjaWKategorii() {
        assertEquals(new SprzetId("ROW-1"), fabryka.utworz(KategoriaSprzetu.ROWER, "Rower A").id());
        assertEquals(new SprzetId("ROW-2"), fabryka.utworz(KategoriaSprzetu.ROWER, "Rower B").id());
        assertEquals(new SprzetId("KAJ-1"), fabryka.utworz(KategoriaSprzetu.KAJAK, "Kajak").id());
    }

    @Test
    @DisplayName("Bez podanej stawki sprzęt dostaje domyślną stawkę kategorii")
    void domyslnaStawka() {
        assertEquals(Pieniadze.zl(80), fabryka.utworz(KategoriaSprzetu.KAJAK, "Kajak").stawkaDzienna());
        assertEquals(Pieniadze.zl(99), fabryka.utworz(KategoriaSprzetu.KAJAK, "Kajak", Pieniadze.zl(99))
                .stawkaDzienna());
    }

    @Test
    @DisplayName("Odrzucony egzemplarz nie zużywa numeru w kategorii")
    void bladNieZuzywaNumeru() {
        assertThrows(NieprawidloweDane.class, () -> fabryka.utworz(KategoriaSprzetu.NARTY, ""));

        assertEquals(new SprzetId("NAR-1"), fabryka.utworz(KategoriaSprzetu.NARTY, "Narty").id());
    }
}
