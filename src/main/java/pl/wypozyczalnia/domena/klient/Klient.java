package pl.wypozyczalnia.domena.klient;

import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.wspolne.Encja;
import pl.wypozyczalnia.domena.wspolne.NieprawidlowaKwota;
import pl.wypozyczalnia.domena.wspolne.NieprawidloweDane;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Agregat klienta. Jedyny punkt wejścia do zmian w wypożyczeniach klienta,
 * dzięki czemu reguł biznesowych nie da się obejść z zewnątrz.
 */
public class Klient implements Encja<KlientId> {

    public static final int LIMIT_AKTYWNYCH_WYPOZYCZEN = 3;

    private final KlientId id;
    private final String imieNazwisko;
    private final Email email;
    private final List<Wypozyczenie> wypozyczenia = new ArrayList<>();
    private Pieniadze zadluzenie = Pieniadze.ZERO;

    public Klient(KlientId id, String imieNazwisko, Email email) {
        this.id = Objects.requireNonNull(id);
        this.email = Objects.requireNonNull(email);
        if (imieNazwisko == null || imieNazwisko.isBlank()) {
            throw new NieprawidloweDane("Imię i nazwisko klienta są wymagane");
        }
        this.imieNazwisko = imieNazwisko.trim();
    }

    public Wypozyczenie wypozycz(SprzetId sprzetId, OkresWypozyczenia okres,
                                 Pieniadze stawkaDzienna, Pieniadze oplata) {
        sprawdzMozliwoscWypozyczenia();
        WypozyczenieId idWypozyczenia = new WypozyczenieId(id + "/" + (wypozyczenia.size() + 1));
        Wypozyczenie wypozyczenie = new Wypozyczenie(idWypozyczenia, sprzetId, okres, stawkaDzienna, oplata);
        wypozyczenia.add(wypozyczenie);
        return wypozyczenie;
    }

    /**
     * Sprawdza reguły klienta bez zmiany stanu, aby przypadek użycia mógł je
     * zweryfikować, zanim zmieni stan innych agregatów.
     */
    public void sprawdzMozliwoscWypozyczenia() {
        if (czyZablokowany()) {
            throw new KlientZablokowany("Klient " + id + " ma nieopłacone zadłużenie "
                    + zadluzenie + " – wypożyczenie zablokowane do czasu spłaty");
        }
        if (aktywneWypozyczenia().size() >= LIMIT_AKTYWNYCH_WYPOZYCZEN) {
            throw new PrzekroczonyLimitWypozyczen("Klient " + id + " ma już "
                    + LIMIT_AKTYWNYCH_WYPOZYCZEN + " aktywne wypożyczenia – najpierw zwróć sprzęt");
        }
    }

    public Wypozyczenie zwroc(SprzetId sprzetId, LocalDate dataZwrotu) {
        Wypozyczenie wypozyczenie = wypozyczenia.stream()
                .filter(w -> w.czyAktywne() && w.sprzetId().equals(sprzetId))
                .findFirst()
                .orElseThrow(() -> new BrakAktywnegoWypozyczenia(
                        "Klient " + id + " nie ma aktywnego wypożyczenia sprzętu " + sprzetId));
        Pieniadze kara = wypozyczenie.zakoncz(dataZwrotu);
        zadluzenie = zadluzenie.dodaj(kara);
        return wypozyczenie;
    }

    /**
     * Spłaca całość lub część zadłużenia. Wpłata nie może przekroczyć zadłużenia.
     */
    public void splac(Pieniadze kwota) {
        if (kwota.czyZero()) {
            throw new NieprawidlowaKwota("Kwota wpłaty musi być większa od zera");
        }
        if (kwota.czyWiekszeNiz(zadluzenie)) {
            throw new NieprawidlowaKwota("Wpłata " + kwota + " przekracza zadłużenie " + zadluzenie);
        }
        zadluzenie = zadluzenie.odejmij(kwota);
    }

    public boolean czyZablokowany() {
        return !zadluzenie.czyZero();
    }

    public List<Wypozyczenie> aktywneWypozyczenia() {
        return wypozyczenia.stream().filter(Wypozyczenie::czyAktywne).toList();
    }

    public List<Wypozyczenie> wypozyczenia() {
        return List.copyOf(wypozyczenia);
    }

    public long liczbaZakonczonychWypozyczen() {
        return wypozyczenia.stream().filter(w -> !w.czyAktywne()).count();
    }

    @Override
    public KlientId id() {
        return id;
    }

    public String imieNazwisko() {
        return imieNazwisko;
    }

    public Email email() {
        return email;
    }

    public Pieniadze zadluzenie() {
        return zadluzenie;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Klient inny && id.equals(inny.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
