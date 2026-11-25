package pl.wypozyczalnia.aplikacja.zdarzenia;

import pl.wypozyczalnia.domena.zdarzenia.ZdarzenieDomenowe;

/**
 * Obserwator zdarzeń określonego typu.
 *
 * @param <T> typ obsługiwanych zdarzeń
 */
@FunctionalInterface
public interface SluchaczZdarzen<T extends ZdarzenieDomenowe> {

    void obsluz(T zdarzenie);
}
