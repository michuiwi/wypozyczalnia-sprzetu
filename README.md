# Wypożyczalnia sprzętu sportowego

Aplikacja konsolowa w Javie obsługująca wypożyczalnię sprzętu sportowego:
wypożyczenia z limitami, rozliczanie opłat i kar za spóźniony zwrot,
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

## Uruchomienie testów

```bash
mvn test
```
