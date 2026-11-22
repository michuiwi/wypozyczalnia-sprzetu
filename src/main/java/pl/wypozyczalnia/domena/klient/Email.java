package pl.wypozyczalnia.domena.klient;

import pl.wypozyczalnia.domena.wspolne.NieprawidloweDane;

import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Adres e-mail klienta, przechowywany małymi literami.
 */
public record Email(String wartosc) {

    private static final Pattern WZORZEC = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");

    public Email {
        if (wartosc == null || !WZORZEC.matcher(wartosc.trim()).matches()) {
            throw new NieprawidloweDane("Niepoprawny adres e-mail: " + wartosc);
        }
        wartosc = wartosc.trim().toLowerCase(Locale.ROOT);
    }

    @Override
    public String toString() {
        return wartosc;
    }
}
