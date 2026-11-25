package pl.wypozyczalnia.aplikacja;

import pl.wypozyczalnia.domena.wspolne.Encja;
import pl.wypozyczalnia.domena.wspolne.Repozytorium;

/**
 * Wspólne wyszukiwanie encji wymaganych przez przypadki użycia.
 */
final class Wyszukiwanie {

    private Wyszukiwanie() {
    }

    /**
     * Zwraca encję o podanym identyfikatorze albo zgłasza {@link ZasobNieIstnieje}
     * z komunikatem zrozumiałym dla użytkownika.
     *
     * @param rodzaj nazwa rodzaju encji w dopełniaczu, np. "klienta"
     */
    static <T extends Encja<ID>, ID> T wymagaj(Repozytorium<T, ID> repozytorium, ID id, String rodzaj) {
        return repozytorium.znajdz(id)
                .orElseThrow(() -> new ZasobNieIstnieje("Nie ma " + rodzaj + " o identyfikatorze " + id));
    }
}
