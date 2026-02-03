# INF123-11: Testy funkcjonalne i weryfikacja poprawności wyświetlania

## Testy jednostkowe

- **PointsRepositoryTest** – weryfikacja zwracania punktów (getAllPoints, getPointById, getPointsByPostalCode, getPointsByAddressQuery).
- **AuthRepositoryTest** – weryfikacja rejestracji i weryfikacji kodem (requestVerificationCode, verifyAndRegister).

Uruchomienie: `./gradlew test` (testy JVM).

## Checklist weryfikacji wyświetlania (ręczna)

1. **Mapa** – wyświetla się mapa z domyślnym centrum (Warszawa), markery punktów są widoczne.
2. **Geolokalizacja** – po przyznaniu uprawnień widać niebieską kropkę „moja lokalizacja” i przycisk centrowania.
3. **Widok szczegółowy** – kliknięcie w marker otwiera panel z nazwą, adresem, kodem pocztowym i przyjmowanymi surowcami.
4. **Wyszukiwarka** – wpisanie ulicy (np. „Marszałkowska”) lub kodu (np. „00-590”) filtruje punkty na mapie.
5. **Rejestracja** – ekran e-mail → wysłanie kodu (symulacja) → wpisanie kodu → rejestracja i przejście do mapy.
6. **Ulubione** – w widoku szczegółowym przycisk „Dodaj do ulubionych” / „Usuń z ulubionych” zmienia stan i zapisuje w DataStore.

---

*Task: INF123-11 | Testy funkcjonalne i weryfikacja poprawności wyświetlania*
