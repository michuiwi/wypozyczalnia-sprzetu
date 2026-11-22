package pl.wypozyczalnia.infrastruktura;

import pl.wypozyczalnia.domena.wspolne.Encja;
import pl.wypozyczalnia.domena.wspolne.Repozytorium;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * Generyczne repozytorium przechowujące encje w pamięci.
 * LinkedHashMap daje wyszukiwanie po identyfikatorze w O(1)
 * i zachowuje kolejność dodawania przy wyświetlaniu list.
 *
 * @param <T>  typ encji
 * @param <ID> typ identyfikatora encji
 */
public class RepozytoriumWPamieci<T extends Encja<ID>, ID> implements Repozytorium<T, ID> {

    private final Map<ID, T> encje = new LinkedHashMap<>();

    @Override
    public void zapisz(T encja) {
        Objects.requireNonNull(encja, "Encja jest wymagana");
        encje.put(encja.id(), encja);
    }

    @Override
    public Optional<T> znajdz(ID id) {
        return Optional.ofNullable(encje.get(id));
    }

    @Override
    public List<T> wszystkie() {
        return List.copyOf(encje.values());
    }

    protected List<T> wyszukaj(Predicate<? super T> warunek) {
        return encje.values().stream().filter(warunek).toList();
    }

    protected Optional<T> wyszukajPierwszy(Predicate<? super T> warunek) {
        return encje.values().stream().filter(warunek).findFirst();
    }
}
