# EcoFinder

Aplikacja mobilna (Android) do lokalizacji recyklomatów. Projekt realizowany w ramach przedmiotu związanego z zarządzaniem projektami IT, z integracją z Jirą.

## Opis projektu

EcoFinder umożliwia użytkownikom wyszukiwanie punktów z recyklomatami na mapie, filtrowanie wyników oraz zarządzanie ulubionymi lokalizacjami. Projekt obejmuje m.in.:

- **Core aplikacji i mapa** – integracja API mapy, baza punktów, geolokalizacja, widok szczegółowy
- **System filtrów i wyszukiwania** – wyszukiwarka adresowa, po kodzie pocztowym, interfejs szukajki
- **Moduł użytkownika** – rejestracja e-mail, weryfikacja kodem, system „ulubione”

## Technologie

- Android (Kotlin)
- Gradle (Kotlin DSL)

## Repozytorium i Jira

Projekt jest powiązany z zadaniami w Jirze. Lista zadań znajduje się w pliku **`docs/Jira-2.csv`**.

### Konwencja commitów (podpinanie do Jiry)

Aby commity były powiązane z zadaniami w Jirze, używaj w treści commita **klucza zgłoszenia**, np.:

```
INF123-1 Inicjalizacja projektu Android
INF123-7 Integracja API mapy Google
INF123-12 Implementacja wyszukiwarki adresowej
```

Możesz też używać formy: `[INF123-1] Opis zmiany` – zależnie od konfiguracji integracji Jira z repozytorium.

## Struktura

- `app/` – moduł aplikacji (UI, logika, testy)
- `docs/` – dokumentacja projektu, eksport zadań Jira (CSV)

## Uruchomienie

1. Otwórz projekt w Android Studio.
2. Skonfiguruj `local.properties` (ścieżka SDK) – plik jest w `.gitignore`.
3. Zbuduj i uruchom: Run → Run 'app'.

---

*Projekt zarządzany w Jirze; repozytorium przygotowane pod późniejsze połączenie z Jirą.*
