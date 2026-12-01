# 🎄 Adwentowy Trening

Natywna aplikacja Android (Kotlin + Jetpack Compose), a nie skrót do strony internetowej.

## Funkcje
- kalendarz 2–27 grudnia,
- 70 zadań społecznych o stopniowanym poziomie trudności,
- 105 punktów na start,
- zakup wybranego zadania za 20–30 pkt,
- darmowe losowanie zadania,
- zmiana przydzielonego zadania za 35 pkt,
- +5 pkt za wykonanie zadania,
- poranne podsumowanie poprzedniego dnia,
- lokalny zapis danych na telefonie (bez konta i internetu),
- zadania już przydzielone są oznaczane jako wykorzystane.

## Jak zbudować APK przez GitHub
1. Utwórz nowe repozytorium na GitHubie.
2. Wypakuj zawartość tego folderu i wgraj ją do repozytorium.
3. Otwórz zakładkę **Actions** i uruchom workflow **Build Android APK** (albo zrób push do gałęzi `main`).
4. Po zakończeniu otwórz wykonany workflow, w sekcji **Artifacts** pobierz `Adwentowy-Trening-APK`.
5. Rozpakuj pobrany plik ZIP i zainstaluj `app-debug.apk` na telefonie z Androidem. Jeśli Android zapyta, zezwól na instalację aplikacji pobranej z używanej przeglądarki/menedżera plików.

## Budowanie lokalnie
Wymagane: JDK 17 i Android SDK. W katalogu projektu uruchom:
```bash
gradle assembleDebug
```
APK znajdziesz w `app/build/outputs/apk/debug/app-debug.apk`.

## Ważne
- Dane są przechowywane lokalnie na urządzeniu. Odinstalowanie aplikacji może je usunąć.
- Aplikacja używa bieżącego dnia miesiąca w grudniu. Poza grudniem pokazuje dzień 2, żeby można było ją przetestować.
- Punkty i postęp są zapisywane lokalnie.
