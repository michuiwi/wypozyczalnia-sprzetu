package pl.wypozyczalnia.domena.zdarzenia;

import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.klient.OkresWypozyczenia;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

public record SprzetWypozyczony(KlientId klientId, SprzetId sprzetId, OkresWypozyczenia okres,
                                Pieniadze oplata) implements ZdarzenieDomenowe {

    @Override
    public String opis() {
        return "Klient " + klientId + " wypożyczył " + sprzetId + " na okres " + okres + " za " + oplata;
    }
}
