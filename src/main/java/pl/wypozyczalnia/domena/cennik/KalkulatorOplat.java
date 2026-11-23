package pl.wypozyczalnia.domena.cennik;

import java.util.Comparator;
import java.util.List;

/**
 * Wybiera najkorzystniejszą dla klienta politykę cenową spośród tych,
 * które dotyczą danego wypożyczenia. Rabaty się nie sumują.
 */
public class KalkulatorOplat {

    private final List<PolitykaCenowa> polityki;

    public KalkulatorOplat(List<PolitykaCenowa> polityki) {
        if (polityki.isEmpty()) {
            throw new IllegalArgumentException("Wymagana jest co najmniej jedna polityka cenowa");
        }
        this.polityki = List.copyOf(polityki);
    }

    public static KalkulatorOplat zDomyslnymiPolitykami() {
        return new KalkulatorOplat(List.of(
                new CenaStandardowa(), new RabatStalegoKlienta(), new RabatDlugoterminowy()));
    }

    public Wycena wycen(KontekstCeny kontekst) {
        return polityki.stream()
                .filter(polityka -> polityka.czyDotyczy(kontekst))
                .map(polityka -> new Wycena(polityka.oblicz(kontekst), polityka.nazwa()))
                .min(Comparator.comparing(Wycena::kwota))
                .orElseThrow(() -> new IllegalStateException("Żadna polityka cenowa nie objęła wypożyczenia"));
    }
}
