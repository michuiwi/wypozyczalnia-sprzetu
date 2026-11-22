package pl.wypozyczalnia.infrastruktura;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.wspolne.Encja;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RepozytoriumWPamieciTest {

    private record Notatka(Integer id, String tresc) implements Encja<Integer> {
    }

    private final RepozytoriumWPamieci<Notatka, Integer> repozytorium = new RepozytoriumWPamieci<>();

    @Test
    @DisplayName("Zapisaną encję można odnaleźć po identyfikatorze")
    void zapisIOdczyt() {
        Notatka notatka = new Notatka(1, "a");
        repozytorium.zapisz(notatka);

        assertEquals(Optional.of(notatka), repozytorium.znajdz(1));
    }

    @Test
    @DisplayName("Brak encji oznacza pusty Optional zamiast null")
    void brakEncji() {
        assertEquals(Optional.empty(), repozytorium.znajdz(42));
    }

    @Test
    @DisplayName("Ponowny zapis encji o tym samym id zastępuje poprzednią wersję")
    void ponownyZapisNadpisuje() {
        repozytorium.zapisz(new Notatka(1, "a"));
        repozytorium.zapisz(new Notatka(1, "b"));

        assertEquals(List.of(new Notatka(1, "b")), repozytorium.wszystkie());
    }

    @Test
    @DisplayName("Lista wszystkich encji zachowuje kolejność dodania i jest niemodyfikowalna")
    void listaWszystkich() {
        repozytorium.zapisz(new Notatka(2, "b"));
        repozytorium.zapisz(new Notatka(1, "a"));

        List<Notatka> wszystkie = repozytorium.wszystkie();

        assertEquals(List.of(new Notatka(2, "b"), new Notatka(1, "a")), wszystkie);
        assertThrows(UnsupportedOperationException.class, wszystkie::clear);
    }
}
