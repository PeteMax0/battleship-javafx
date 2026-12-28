# Schiffe versenken – JavaFX

Unser Gruppenprojekt für **Grundlagen der Programmierung**. Wir entwickeln Schiffe versenken mit JavaFX. Geplant sind die Spielmodi **Mensch gegen Mensch** und **Mensch gegen Computer**.

> **Wichtig:** Das Repository enthält im Moment nur das Grundgerüst. Die Klassen sind absichtlich noch fast leer. Das ist normal: Wir teilen zuerst die Arbeit auf und füllen die Klassen danach Schritt für Schritt.

---

## 1. Was soll das fertige Spiel können?

- Zwei Spielfelder mit je 10 Spalten und 10 Zeilen anzeigen.
- Schiffe horizontal oder vertikal platzieren.
- Verhindern, dass Schiffe aus dem Spielfeld ragen oder sich überlappen.
- Schiffe wahlweise automatisch zufällig platzieren.
- Abwechselnd schießen lassen.
- Treffer und Wasser sichtbar markieren.
- Verhindern, dass dasselbe Feld mehrmals beschossen wird.
- Erkennen, wann ein Schiff versenkt ist.
- Erkennen, wann ein Spieler gewonnen hat.
- Eine neue Runde starten können.
- Einen Computergegner anbieten, der gültige, noch nicht beschossene Felder auswählt.

---

## 2. Voraussetzungen und Programm starten

Ihr braucht:

- **JDK 21**
- **Maven 3.9 oder neuer**
- Eine IDE, zum Beispiel IntelliJ IDEA oder Eclipse

JavaFX und JUnit werden über Maven eingebunden. Ihr müsst JavaFX daher nicht separat herunterladen.

### Projekt öffnen

1. Repository von GitHub herunterladen oder mit Git klonen.
2. Den Projektordner in IntelliJ IDEA oder Eclipse öffnen.
3. Warten, bis Maven alle Abhängigkeiten geladen hat.
4. Prüfen, ob als Projekt-JDK Java 21 eingestellt ist.

### Anwendung starten

Im Terminal im Hauptordner des Projekts ausführen:

```bash
mvn clean javafx:run
```

**Hinweis:** Das Fenster ist noch nicht fertig implementiert. Dass momentan noch kein richtiges Spiel erscheint, ist beabsichtigt.

### Tests starten

```bash
mvn test
```

---

## 3. Wo liegt was?

Die wichtigsten Dateien liegen hier:

```text
battleship-javafx/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    ├── main/
    │   └── java/
    │       └── at/
    │           └── battleship/
    │               ├── Main.java
    │               ├── Game.java
    │               ├── Player.java
    │               ├── ComputerPlayer.java
    │               ├── Board.java
    │               ├── Ship.java
    │               ├── Cell.java
    │               ├── GameController.java
    │               ├── MenuController.java
    │               ├── MainMenu.java
    │               ├── GameView.java
    │               └── AppLogger.java
    └── test/
        └── java/
            └── at/
                └── battleship/
```

- `src/main/java`: Hier kommt der normale Programmcode hinein.
- `src/test/java`: Hier kommen automatisierte Tests hinein.
- `pom.xml`: Hier stehen Java-Version, Bibliotheken und Startkonfiguration.
- `README.md`: Diese Anleitung.

**Package-Regel:** Jede unserer Java-Dateien beginnt mit `package at.battleship;`. Neue Klassen gehören ebenfalls in dieses Package, sofern wir die Struktur nicht gemeinsam ändern.

---

## 4. Welche Klasse macht was?

Die Klassen sind derzeit Platzhalter. Die folgende Beschreibung legt fest, wofür sie gedacht sind. Bitte besprecht Änderungen an diesen Zuständigkeiten im Team, damit nicht zwei Personen dieselbe Aufgabe unterschiedlich lösen.

| Klasse | Aufgabe |
|---|---|
| `Main` | Startet JavaFX und öffnet das Hauptfenster. |
| `MainMenu` | Enthält die sichtbaren Elemente des Startmenüs, z. B. die Auswahl des Spielmodus. |
| `MenuController` | Reagiert auf Klicks im Startmenü und startet den gewünschten Spielmodus. |
| `GameView` | Zeigt das eigentliche Spiel an: Spielfelder, Schüsse, Treffer und Meldungen. |
| `GameController` | Verbindet die Spielansicht mit der Spiellogik. Nimmt z. B. einen Klick auf ein Feld entgegen und veranlasst einen Schuss. |
| `Game` | Verwaltet den Ablauf: aktueller Spieler, Spielzüge, Schüsse und Siegbedingung. |
| `Player` | Stellt einen menschlichen Spieler dar und besitzt dessen Spielfeld. |
| `ComputerPlayer` | Ist ein spezieller Spieler und entscheidet, auf welches Feld der Computer schießt. Er erbt von `Player`. |
| `Board` | Verwaltet das 10×10-Spielfeld und prüft Platzierungen und Schüsse. |
| `Cell` | Stellt genau ein Feld dar. Speichert z. B., ob dort ein Schiff liegt und ob das Feld bereits beschossen wurde. |
| `Ship` | Stellt ein Schiff dar. Speichert seine Länge, Position und Treffer. |
| `AppLogger` | Zentrale Stelle für Protokollmeldungen, z. B. Spielstart, ungültige Platzierung oder Fehler. |

### Wie hängen die Klassen zusammen?

Ein grober Ablauf:

1. `Main` startet das Fenster.
2. `MainMenu` zeigt die Auswahl an. `MenuController` verarbeitet die Auswahl.
3. `GameController` erstellt bzw. steuert ein `Game` und zeigt die `GameView`.
4. `Game` verwaltet zwei `Player`-Objekte. Im Computer-Modus ist einer davon ein `ComputerPlayer`.
5. Jeder `Player` besitzt ein `Board`.
6. Ein `Board` besteht aus 100 `Cell`-Objekten und verwaltet die darauf platzierten `Ship`-Objekte.
7. Bei einem Klick auf ein gegnerisches Feld meldet der Controller den Schuss an `Game`. Die Spiellogik prüft das Ergebnis und die Ansicht zeigt es an.
8. `AppLogger` kann wichtige Ereignisse protokollieren. Er soll nicht selbst Spielregeln entscheiden.

**Merksatz:** Die View zeigt etwas an. Der Controller vermittelt. Die Spiellogik entscheidet. Das Board und die Schiffe speichern den Spielzustand.

---

## 5. Vorgehensweise

Arbeitet am besten in dieser Reihenfolge:

1. **Absprechen:** Einigt euch auf gemeinsame Methodennamen und darauf, wie Zeilen, Spalten und Schuss-Ergebnisse dargestellt werden.
2. **Spielfeld bauen:** `Cell`, `Ship` und `Board` implementieren und testen.
3. **Spielregeln bauen:** `Player`, `ComputerPlayer` und `Game` implementieren.
4. **Oberfläche bauen:** `MainMenu`, `GameView` und Controller mit der Spiellogik verbinden.
5. **Gemeinsam testen:** Beide Spielmodi ausprobieren und Fehler beheben.

**Wichtig:** Die Spiellogik soll unabhängig von JavaFX funktionieren. Die Oberfläche zeigt Ergebnisse nur an und entscheidet nicht selbst über Treffer oder Siege.

## 6. Logger

Für Protokollmeldungen gibt es die Klasse `AppLogger`. Wir verwenden Java's eingebautes `java.util.logging`; eine zusätzliche Bibliothek ist nicht nötig.

Beispiel für die Verwendung:

```java
AppLogger.getLogger().info("Game started");
AppLogger.getLogger().warning("Invalid ship placement");
```

Der Logger soll wichtige Ereignisse und Fehler festhalten, aber keine Spielregeln enthalten. Die zuständige Person stimmt mit dem Team ab, welche Ereignisse protokolliert werden.

## 7. Tests und GitHub

- Tests kommen in `src/test/java`. JUnit 5 ist bereits eingerichtet.
- Testet mindestens: gültige/ungültige Schiffsplatzierung, Treffer, Wasser, doppelte Schüsse und Siegbedingung.
- Arbeitet für größere Aufgaben auf eigenen Branches und nicht direkt auf `main`.
- Erstellt nach euren Änderungen einen Pull Request, damit der Code geprüft und zusammengeführt werden kann.
- Sprecht Änderungen an gemeinsam verwendeten Klassen vorher ab.

Beispiel:

```bash
git switch -c feature/board
git add .
git commit -m "Implement board"
git push -u origin feature/board
```

## 8. Aktueller Stand

Das Maven-Grundgerüst, JavaFX, JUnit und die leeren Klassen sind vorhanden. Die Spiellogik, Oberfläche, Tests und Logger-Funktionen müssen noch implementiert werden.
