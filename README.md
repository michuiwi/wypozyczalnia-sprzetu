# Wypożyczalnia sprzętu sportowego

Aplikacja konsolowa w Javie obsługująca wypożyczalnię sprzętu sportowego:
wypożyczenia z limitami, rozliczanie opłat z rabatami, kary za spóźniony zwrot,
blokadę zadłużonych klientów oraz cykl serwisowy sprzętu.

## Wymagania

- Java 21 (JDK)
- Apache Maven 3.9+

Sprawdzenie instalacji:

```bash
java -version
mvn -v
```

## Budowanie

```bash
mvn clean package
```

Polecenie kompiluje kod, uruchamia wszystkie testy i tworzy plik `target/wypozyczalnia.jar`.

## Uruchomienie aplikacji

```bash
java -jar target/wypozyczalnia.jar
```

Jeśli w konsoli Windows polskie znaki wyświetlają się niepoprawnie, przed uruchomieniem wpisz `chcp 65001`.

## Uruchomienie testów

```bash
mvn test
```

Testy jednostkowe i scenariusze BDD (pakiet `pl.wypozyczalnia.bdd`) uruchamiają się razem.

## Struktura projektu

| Pakiet | Warstwa | Zawartość |
|---|---|---|
| `pl.wypozyczalnia.domena` | domena | encje, obiekty wartości, agregat `Klient`, cennik, zdarzenia, interfejsy repozytoriów |
| `pl.wypozyczalnia.aplikacja` | aplikacja | przypadki użycia, łańcuch reguł wniosku, publikowanie zdarzeń |
| `pl.wypozyczalnia.infrastruktura` | infrastruktura | repozytoria w pamięci, dziennik zdarzeń, powiadomienia, dane startowe |
| `pl.wypozyczalnia.ui` | interfejs użytkownika | menu konsolowe, polecenia menu, czytnik danych |
| `pl.wypozyczalnia.Aplikacja` | – | punkt startowy, ręczne składanie obiektów |

Warstwa domeny nie zależy od żadnej innej warstwy.

## Dane startowe

Po uruchomieniu aplikacja zawiera przykładowe dane:

- **K-1 Anna Nowak** – stała klientka (5 zakończonych wypożyczeń), dostaje rabat 10%,
- **K-2 Piotr Wiśniewski** – ma przeterminowane wypożyczenie roweru **ROW-2** (zwrot naliczy karę),
- **K-3 Maria Zielińska** – nowa klientka,
- 7 egzemplarzy sprzętu: narty, snowboard, rowery, rower elektryczny i kajak.
