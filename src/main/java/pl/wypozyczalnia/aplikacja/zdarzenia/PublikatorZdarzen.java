package pl.wypozyczalnia.aplikacja.zdarzenia;

import pl.wypozyczalnia.domena.zdarzenia.ZdarzenieDomenowe;

/**
 * Jedyna operacja, której potrzebują przypadki użycia: ogłoszenie zdarzenia.
 */
@FunctionalInterface
public interface PublikatorZdarzen {

    void publikuj(ZdarzenieDomenowe zdarzenie);
}
