package pl.wypozyczalnia.domena.cennik;

import pl.wypozyczalnia.domena.wspolne.Pieniadze;

public class CenaStandardowa implements PolitykaCenowa {

    @Override
    public String nazwa() {
        return "cena standardowa";
    }

    @Override
    public boolean czyDotyczy(KontekstCeny kontekst) {
        return true;
    }

    @Override
    public Pieniadze oblicz(KontekstCeny kontekst) {
        return kontekst.cenaBazowa();
    }
}
