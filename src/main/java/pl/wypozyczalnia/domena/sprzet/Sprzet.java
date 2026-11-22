package pl.wypozyczalnia.domena.sprzet;

import pl.wypozyczalnia.domena.wspolne.Encja;
import pl.wypozyczalnia.domena.wspolne.NieprawidloweDane;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

import java.util.Objects;

/**
 * Egzemplarz sprzętu w wypożyczalni. Jego status zmienia się
 * przy wypożyczeniu, zwrocie i obsłudze serwisowej.
 */
public class Sprzet implements Encja<SprzetId> {

    private final SprzetId id;
    private final String nazwa;
    private final KategoriaSprzetu kategoria;
    private final Pieniadze stawkaDzienna;
    private StatusSprzetu status;

    public Sprzet(SprzetId id, String nazwa, KategoriaSprzetu kategoria, Pieniadze stawkaDzienna) {
        this.id = Objects.requireNonNull(id);
        this.kategoria = Objects.requireNonNull(kategoria);
        this.stawkaDzienna = Objects.requireNonNull(stawkaDzienna);
        if (nazwa == null || nazwa.isBlank()) {
            throw new NieprawidloweDane("Nazwa sprzętu nie może być pusta");
        }
        if (stawkaDzienna.czyZero()) {
            throw new NieprawidloweDane("Stawka dzienna musi być większa od zera");
        }
        this.nazwa = nazwa.trim();
        this.status = StatusSprzetu.DOSTEPNY;
    }

    public void wypozycz() {
        wymagajStatusu(StatusSprzetu.DOSTEPNY, "wypożyczyć");
        status = StatusSprzetu.WYPOZYCZONY;
    }

    public void zwrocSprawny() {
        wymagajStatusu(StatusSprzetu.WYPOZYCZONY, "zwrócić");
        status = StatusSprzetu.DOSTEPNY;
    }

    public void zwrocUszkodzony() {
        wymagajStatusu(StatusSprzetu.WYPOZYCZONY, "zwrócić");
        status = StatusSprzetu.W_SERWISIE;
    }

    public void zakonczSerwis() {
        wymagajStatusu(StatusSprzetu.W_SERWISIE, "zakończyć serwisu");
        status = StatusSprzetu.DOSTEPNY;
    }

    private void wymagajStatusu(StatusSprzetu wymagany, String operacja) {
        if (status != wymagany) {
            throw new NiedozwolonaZmianaStatusu("Nie można " + operacja + " sprzętu " + id
                    + " – status: " + status.opis() + ", wymagany: " + wymagany.opis());
        }
    }

    public boolean czyDostepny() {
        return status == StatusSprzetu.DOSTEPNY;
    }

    @Override
    public SprzetId id() {
        return id;
    }

    public String nazwa() {
        return nazwa;
    }

    public KategoriaSprzetu kategoria() {
        return kategoria;
    }

    public Pieniadze stawkaDzienna() {
        return stawkaDzienna;
    }

    public StatusSprzetu status() {
        return status;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Sprzet inny && id.equals(inny.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
