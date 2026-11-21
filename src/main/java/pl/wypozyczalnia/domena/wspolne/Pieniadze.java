package pl.wypozyczalnia.domena.wspolne;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Niemutowalna kwota pieniężna w złotych, zaokrąglana do groszy.
 */
public record Pieniadze(BigDecimal kwota) implements Comparable<Pieniadze> {

    public static final Pieniadze ZERO = new Pieniadze(BigDecimal.ZERO);

    public Pieniadze {
        Objects.requireNonNull(kwota, "Kwota jest wymagana");
        if (kwota.signum() < 0) {
            throw new NieprawidlowaKwota("Kwota nie może być ujemna: " + kwota);
        }
        kwota = kwota.setScale(2, RoundingMode.HALF_UP);
    }

    public static Pieniadze zl(String kwota) {
        try {
            return new Pieniadze(new BigDecimal(kwota.trim().replace(',', '.')));
        } catch (NumberFormatException e) {
            throw new NieprawidlowaKwota("Niepoprawny zapis kwoty: " + kwota);
        }
    }

    public static Pieniadze zl(long kwota) {
        return new Pieniadze(BigDecimal.valueOf(kwota));
    }

    public Pieniadze dodaj(Pieniadze inne) {
        return new Pieniadze(kwota.add(inne.kwota));
    }

    public Pieniadze odejmij(Pieniadze inne) {
        if (inne.czyWiekszeNiz(this)) {
            throw new NieprawidlowaKwota("Nie można odjąć " + inne + " od " + this);
        }
        return new Pieniadze(kwota.subtract(inne.kwota));
    }

    public Pieniadze razy(int mnoznik) {
        return new Pieniadze(kwota.multiply(BigDecimal.valueOf(mnoznik)));
    }

    public Pieniadze procent(int procent) {
        return new Pieniadze(kwota.multiply(BigDecimal.valueOf(procent))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP));
    }

    public boolean czyWiekszeNiz(Pieniadze inne) {
        return compareTo(inne) > 0;
    }

    public boolean czyZero() {
        return kwota.signum() == 0;
    }

    @Override
    public int compareTo(Pieniadze inne) {
        return kwota.compareTo(inne.kwota);
    }

    @Override
    public String toString() {
        return kwota.toPlainString() + " zł";
    }
}
