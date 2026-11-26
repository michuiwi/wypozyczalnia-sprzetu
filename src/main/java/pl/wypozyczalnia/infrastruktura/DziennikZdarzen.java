package pl.wypozyczalnia.infrastruktura;

import pl.wypozyczalnia.aplikacja.zdarzenia.HistoriaZdarzen;
import pl.wypozyczalnia.aplikacja.zdarzenia.SluchaczZdarzen;
import pl.wypozyczalnia.domena.zdarzenia.ZdarzenieDomenowe;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/**
 * Obserwator zapisujący ostatnie zdarzenia w pamięci.
 * ArrayDeque pozwala tanio dopisywać na końcu i usuwać najstarsze wpisy z początku.
 */
public class DziennikZdarzen implements SluchaczZdarzen<ZdarzenieDomenowe>, HistoriaZdarzen {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final Deque<String> wpisy = new ArrayDeque<>();
    private final int pojemnosc;
    private final Clock zegar;

    public DziennikZdarzen(int pojemnosc, Clock zegar) {
        if (pojemnosc < 1) {
            throw new IllegalArgumentException("Pojemność dziennika musi być dodatnia");
        }
        this.pojemnosc = pojemnosc;
        this.zegar = zegar;
    }

    @Override
    public void obsluz(ZdarzenieDomenowe zdarzenie) {
        if (wpisy.size() == pojemnosc) {
            wpisy.removeFirst();
        }
        wpisy.addLast(LocalDateTime.now(zegar).format(FORMAT) + "  " + zdarzenie.opis());
    }

    @Override
    public List<String> wpisy() {
        return List.copyOf(wpisy);
    }
}
