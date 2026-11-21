package pl.wypozyczalnia.domena.wspolne;

/**
 * Bazowy wyjątek zgłaszany, gdy operacja naruszyłaby regułę biznesową.
 */
public abstract class WyjatekDomenowy extends RuntimeException {

    protected WyjatekDomenowy(String komunikat) {
        super(komunikat);
    }
}
