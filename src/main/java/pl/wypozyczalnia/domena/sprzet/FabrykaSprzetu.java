package pl.wypozyczalnia.domena.sprzet;

import pl.wypozyczalnia.domena.wspolne.Pieniadze;

import java.util.EnumMap;
import java.util.Map;

/**
 * Tworzy egzemplarze sprzętu z czytelnym identyfikatorem (np. ROW-3)
 * numerowanym osobno w każdej kategorii oraz ze stawką z cennika kategorii.
 * Dzięki temu warstwy wyżej nie znają formatu identyfikatorów ani cennika.
 */
public class FabrykaSprzetu {

    private final Map<KategoriaSprzetu, Integer> ostatnieNumery = new EnumMap<>(KategoriaSprzetu.class);

    public Sprzet utworz(KategoriaSprzetu kategoria, String nazwa) {
        return utworz(kategoria, nazwa, kategoria.domyslnaStawkaDzienna());
    }

    public Sprzet utworz(KategoriaSprzetu kategoria, String nazwa, Pieniadze stawkaDzienna) {
        int numer = ostatnieNumery.getOrDefault(kategoria, 0) + 1;
        Sprzet sprzet = new Sprzet(new SprzetId(kategoria.prefiks() + "-" + numer),
                nazwa, kategoria, stawkaDzienna);
        ostatnieNumery.put(kategoria, numer);
        return sprzet;
    }
}
