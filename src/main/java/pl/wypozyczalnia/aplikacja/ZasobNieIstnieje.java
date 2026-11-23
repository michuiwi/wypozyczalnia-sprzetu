package pl.wypozyczalnia.aplikacja;

/**
 * Zgłaszany, gdy przypadek użycia odwołuje się do nieistniejącego klienta lub sprzętu.
 */
public class ZasobNieIstnieje extends RuntimeException {

    public ZasobNieIstnieje(String komunikat) {
        super(komunikat);
    }
}
