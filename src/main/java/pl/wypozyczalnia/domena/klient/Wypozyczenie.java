package pl.wypozyczalnia.domena.klient;

import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.wspolne.Encja;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;

/**
 * Wypożyczenie jednego egzemplarza sprzętu przez klienta.
 * Należy do agregatu {@link Klient} – zmieniać je może tylko klient,
 * dlatego metody modyfikujące mają widoczność pakietową.
 */
public class Wypozyczenie implements Encja<WypozyczenieId> {

    private final WypozyczenieId id;
    private final SprzetId sprzetId;
    private final OkresWypozyczenia okres;
    private final Pieniadze oplata;
    private LocalDate dataZwrotu;

    Wypozyczenie(WypozyczenieId id, SprzetId sprzetId, OkresWypozyczenia okres, Pieniadze oplata) {
        this.id = Objects.requireNonNull(id);
        this.sprzetId = Objects.requireNonNull(sprzetId);
        this.okres = Objects.requireNonNull(okres);
        this.oplata = Objects.requireNonNull(oplata);
    }

    void zakoncz(LocalDate dataZwrotu) {
        if (!czyAktywne()) {
            throw new IllegalStateException("Wypożyczenie " + id + " zostało już zakończone");
        }
        if (dataZwrotu.isBefore(okres.poczatek())) {
            throw new NieprawidlowyOkres("Data zwrotu nie może być wcześniejsza niż początek wypożyczenia");
        }
        this.dataZwrotu = dataZwrotu;
    }

    public boolean czyAktywne() {
        return dataZwrotu == null;
    }

    @Override
    public WypozyczenieId id() {
        return id;
    }

    public SprzetId sprzetId() {
        return sprzetId;
    }

    public OkresWypozyczenia okres() {
        return okres;
    }

    public Pieniadze oplata() {
        return oplata;
    }

    public Optional<LocalDate> dataZwrotu() {
        return Optional.ofNullable(dataZwrotu);
    }
}
