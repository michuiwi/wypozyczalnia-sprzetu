package pl.wypozyczalnia.domena.wspolne;

/**
 * Obiekt domeny posiadający tożsamość niezależną od wartości atrybutów.
 *
 * @param <ID> typ identyfikatora encji
 */
public interface Encja<ID> {

    ID id();
}
