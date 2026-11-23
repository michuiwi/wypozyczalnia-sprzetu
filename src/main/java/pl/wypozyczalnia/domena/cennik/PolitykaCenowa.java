package pl.wypozyczalnia.domena.cennik;

import pl.wypozyczalnia.domena.wspolne.Pieniadze;

/**
 * Strategia wyceny wypożyczenia. Nowa promocja to nowa implementacja,
 * bez zmian w {@link KalkulatorOplat}.
 */
public interface PolitykaCenowa {

    String nazwa();

    boolean czyDotyczy(KontekstCeny kontekst);

    Pieniadze oblicz(KontekstCeny kontekst);
}
