package pl.wypozyczalnia.domena.zdarzenia;

import pl.wypozyczalnia.domena.klient.Email;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

public record NaliczonoKare(KlientId klientId, Email email, Pieniadze kara, Pieniadze zadluzenie)
        implements ZdarzenieDomenowe {

    @Override
    public String opis() {
        return "Klientowi " + klientId + " naliczono karę " + kara + " (zadłużenie: " + zadluzenie + ")";
    }
}
