package pl.wypozyczalnia.domena.zdarzenia;

/**
 * Fakt, który zaszedł w domenie i może zainteresować inne części systemu.
 */
public sealed interface ZdarzenieDomenowe
        permits SprzetWypozyczony, SprzetZwrocony, NaliczonoKare, SerwisZakonczony {

    String opis();
}
