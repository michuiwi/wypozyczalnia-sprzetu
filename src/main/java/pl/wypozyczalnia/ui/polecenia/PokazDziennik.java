package pl.wypozyczalnia.ui.polecenia;

import pl.wypozyczalnia.aplikacja.zdarzenia.HistoriaZdarzen;
import pl.wypozyczalnia.ui.PolecenieMenu;

import java.io.PrintStream;
import java.util.List;

public class PokazDziennik implements PolecenieMenu {

    private final PrintStream wyjscie;
    private final HistoriaZdarzen historia;

    public PokazDziennik(PrintStream wyjscie, HistoriaZdarzen historia) {
        this.wyjscie = wyjscie;
        this.historia = historia;
    }

    @Override
    public String opis() {
        return "Dziennik zdarzeń";
    }

    @Override
    public void wykonaj() {
        List<String> wpisy = historia.wpisy();
        if (wpisy.isEmpty()) {
            wyjscie.println("Brak zdarzeń w tej sesji.");
        }
        wpisy.forEach(wpis -> wyjscie.println("  " + wpis));
    }
}
