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

    /** Za każdy dzień spóźnienia naliczane jest 150% stawki dziennej. */
    public static final int PROCENT_STAWKI_ZA_DZIEN_SPOZNIENIA = 150;

    private final WypozyczenieId id;
    private final SprzetId sprzetId;
    private final OkresWypozyczenia okres;
    private final Pieniadze stawkaDzienna;
    private final Pieniadze oplata;
    private LocalDate dataZwrotu;
    private Pieniadze kara = Pieniadze.ZERO;

    Wypozyczenie(WypozyczenieId id, SprzetId sprzetId, OkresWypozyczenia okres,
                 Pieniadze stawkaDzienna, Pieniadze oplata) {
        this.id = Objects.requireNonNull(id);
        this.sprzetId = Objects.requireNonNull(sprzetId);
        this.okres = Objects.requireNonNull(okres);
        this.stawkaDzienna = Objects.requireNonNull(stawkaDzienna);
        this.oplata = Objects.requireNonNull(oplata);
    }

    /**
     * Kończy wypożyczenie i nalicza karę za każdy dzień spóźnienia.
     *
     * @return naliczona kara (zero przy zwrocie w terminie)
     */
    Pieniadze zakoncz(LocalDate dataZwrotu) {
        if (!czyAktywne()) {
            throw new IllegalStateException("Wypożyczenie " + id + " zostało już zakończone");
        }
        if (dataZwrotu.isBefore(okres.poczatek())) {
            throw new NieprawidlowyOkres("Data zwrotu nie może być wcześniejsza niż początek wypożyczenia");
        }
        this.dataZwrotu = dataZwrotu;
        this.kara = stawkaDzienna
                .razy(okres.dniSpoznienia(dataZwrotu))
                .procent(PROCENT_STAWKI_ZA_DZIEN_SPOZNIENIA);
        return kara;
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

    public Pieniadze stawkaDzienna() {
        return stawkaDzienna;
    }

    public Pieniadze oplata() {
        return oplata;
    }

    public Pieniadze kara() {
        return kara;
    }

    public Optional<LocalDate> dataZwrotu() {
        return Optional.ofNullable(dataZwrotu);
    }
}
