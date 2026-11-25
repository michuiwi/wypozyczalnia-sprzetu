package pl.wypozyczalnia.aplikacja.zdarzenia;

import pl.wypozyczalnia.domena.zdarzenia.ZdarzenieDomenowe;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Podmiot we wzorcu Obserwator: przekazuje zdarzenie wszystkim słuchaczom,
 * którzy zasubskrybowali jego typ (lub typ nadrzędny).
 */
public class SynchronicznyPublikatorZdarzen implements PublikatorZdarzen {

    private final Map<Class<? extends ZdarzenieDomenowe>, List<Consumer<ZdarzenieDomenowe>>> sluchacze =
            new LinkedHashMap<>();

    public <T extends ZdarzenieDomenowe> void subskrybuj(Class<T> typ, SluchaczZdarzen<? super T> sluchacz) {
        sluchacze.computeIfAbsent(typ, klucz -> new ArrayList<>())
                .add(zdarzenie -> sluchacz.obsluz(typ.cast(zdarzenie)));
    }

    @Override
    public void publikuj(ZdarzenieDomenowe zdarzenie) {
        sluchacze.forEach((typ, lista) -> {
            if (typ.isInstance(zdarzenie)) {
                lista.forEach(sluchacz -> sluchacz.accept(zdarzenie));
            }
        });
    }
}
