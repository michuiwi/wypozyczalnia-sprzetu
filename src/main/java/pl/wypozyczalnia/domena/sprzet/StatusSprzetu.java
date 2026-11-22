package pl.wypozyczalnia.domena.sprzet;

public enum StatusSprzetu {

    DOSTEPNY("dostępny"),
    WYPOZYCZONY("wypożyczony"),
    W_SERWISIE("w serwisie");

    private final String opis;

    StatusSprzetu(String opis) {
        this.opis = opis;
    }

    public String opis() {
        return opis;
    }
}
