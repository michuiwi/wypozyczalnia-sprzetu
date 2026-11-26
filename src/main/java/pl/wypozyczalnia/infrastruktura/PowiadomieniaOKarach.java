package pl.wypozyczalnia.infrastruktura;

import pl.wypozyczalnia.aplikacja.zdarzenia.SluchaczZdarzen;
import pl.wypozyczalnia.domena.zdarzenia.NaliczonoKare;

import java.io.PrintStream;

/**
 * Obserwator symulujący wysłanie e-maila do klienta po naliczeniu kary.
 */
public class PowiadomieniaOKarach implements SluchaczZdarzen<NaliczonoKare> {

    private final PrintStream wyjscie;

    public PowiadomieniaOKarach(PrintStream wyjscie) {
        this.wyjscie = wyjscie;
    }

    @Override
    public void obsluz(NaliczonoKare zdarzenie) {
        wyjscie.println("[e-mail do " + zdarzenie.email() + "] Naliczono karę " + zdarzenie.kara()
                + " za spóźniony zwrot. Do spłaty: " + zdarzenie.zadluzenie()
                + ". Do czasu spłaty nowe wypożyczenia są zablokowane.");
    }
}
