# Schiffe versenken – JavaFX

Ein JavaFX-Projekt für **Grundlagen der Programmierung**. Ziel ist eine spielbare Version von Schiffe versenken mit den Modi Mensch gegen Mensch und Mensch gegen Computer.

## Geplante Funktionen

- 10×10-Spielfeld für beide Spieler
- Schiffe platzieren (horizontal und vertikal)
- Gültigkeitsprüfung: keine Überlappungen und keine Platzierung außerhalb des Spielfelds
- Zufällige Schiffsplatzierung als Alternative
- Abwechselnde Spielzüge mit Treffer-/Wasser-Markierung
- Erkennung versenkter Schiffe und des Spielsiegers
- Neustart einer Partie
- Computergegner mit gültigen, noch nicht beschossenen Zufallszügen

## Voraussetzungen

- JDK 21
- Maven 3.9 oder neuer
- JavaFX wird über Maven eingebunden

## Starten

Im Projektverzeichnis ausführen:

```bash
mvn clean javafx:run
```

Tests ausführen:

```bash
mvn test
```

## Projektstruktur

Der Quellcode liegt unter `src/main/java/at/battleship`, Tests unter `src/test/java`.

Die Spiellogik soll unabhängig von der JavaFX-Oberfläche implementiert und getestet werden. Die Oberfläche kommuniziert über Controller mit der Spiellogik.

## Teamarbeit

- Änderungen auf eigenen Feature-Branches entwickeln.
- Aussagekräftige Commit-Nachrichten verwenden.
- Vor dem Zusammenführen Änderungen prüfen.
- Vor größeren Implementierungen Schnittstellen und Zuständigkeiten im Team abstimmen.

## Status

Projektgrundgerüst angelegt. Spiellogik, Spielmodi und vollständige Oberfläche werden schrittweise ergänzt.
