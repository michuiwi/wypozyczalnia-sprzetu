package pl.wypozyczalnia.domena.wspolne;

import java.util.List;
import java.util.Optional;

/**
 * Wspólny kontrakt repozytoriów encji domenowych.
 *
 * @param <T>  typ encji
 * @param <ID> typ identyfikatora encji
 */
public interface Repozytorium<T extends Encja<ID>, ID> {

    void zapisz(T encja);

    Optional<T> znajdz(ID id);

    List<T> wszystkie();
}
