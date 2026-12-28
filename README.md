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

## 5. In welcher Reihenfolge programmieren wir?

Bitte nicht alle gleichzeitig wahllos losprogrammieren. Die Reihenfolge ist wichtig, weil manche Klassen andere Klassen benötigen.

### Schritt 1 – Gemeinsame Regeln absprechen

Bevor ihr Methoden programmiert, einigt euch auf:
- Wie werden Zeilen und Spalten angegeben? Vorschlag: beide beginnen intern bei **0** und gehen bis **9**.
- Wie werden Schiffslängen festgelegt?
- Welche Schiffe gibt es und wie viele davon?
- Wie wird ein Schuss-Ergebnis zurückgegeben? Zum Beispiel als eigener Enum mit `HIT`, `MISS` und `ALREADY_SHOT`.
- Wie werden ungültige Aktionen behandelt? Vorschlag: eine klare Rückmeldung statt eines Programmabsturzes.

Schreibt die vereinbarten Methodennamen und Parameter kurz auf und teilt sie im Team. So kann eine Person eine Klasse verwenden, obwohl die andere sie noch implementiert.

### Schritt 2 – Grundlegende Datenklassen

Zuerst `Cell`, `Ship` und `Board` implementieren.

Empfohlene Reihenfolge:
1. `Cell`: Zustand eines einzelnen Feldes.
2. `Ship`: Länge und Trefferverwaltung.
3. `Board`: 10×10 Felder, Schiffe platzieren und Schüsse verarbeiten.

Diese Klassen sollen zunächst ohne JavaFX funktionieren. Dann kann man sie leichter testen.

### Schritt 3 – Spieler und Spielregeln

Danach:
1. `Player` erhält ein eigenes `Board`.
2. `ComputerPlayer` bekommt eine Methode, die ein noch nicht beschossenes Feld auswählt.
3. `Game` verwaltet die Spieler, den aktuellen Zug, Schüsse und das Spielende.

Wenn diese Teile funktionieren, sollte eine Partie theoretisch bereits über Tests oder vorübergehende Konsolenausgaben spielbar sein.

### Schritt 4 – Oberfläche

Erst jetzt die JavaFX-Oberfläche fertigstellen:
1. `Main` öffnet das Fenster.
2. `MainMenu` zeigt die Spielmodus-Auswahl.
3. `MenuController` startet den Modus.
4. `GameView` zeigt die Spielfelder und Buttons.
5. `GameController` verbindet Klicks mit den Methoden aus `Game`.

Die Oberfläche soll nicht selbst prüfen, ob ein Schiff versenkt ist. Das ist Aufgabe der Spiellogik.

### Schritt 5 – Zusammenführen und testen

- Alle Teile zusammenführen.
- Beide Spielmodi ausprobieren.
- Fehler beheben.
- Tests ergänzen.
- README und Kommentare aktuell halten.

---

## 6. Was soll jede Person beachten?

Wenn ihr eine Klasse implementiert:

1. Öffnet die passende Datei im Ordner `src/main/java/at/battleship`.
2. Lasst die erste Zeile `package at.battleship;` stehen.
3. Ergänzt Attribute und Methoden innerhalb der vorhandenen Klasse.
4. Verwendet verständliche Namen, z. B. `placeShip`, `receiveShot` oder `isSunk`.
5. Macht Attribute nach Möglichkeit `private`.
6. Dokumentiert öffentliche Klassen und wichtige öffentliche Methoden mit JavaDoc.
7. Schreibt Tests für wichtige Regeln.
8. Commitet eure Änderungen auf eurem eigenen Branch.

**Wichtig:** Nicht einfach die komplette Datei einer anderen Person überschreiben. Vor allem bei gemeinsam verwendeten Klassen zuerst absprechen, wer welche Methoden erstellt.

### Was ist ein Branch?

Ein Branch ist eine eigene Arbeitslinie im Git-Repository. So kann jede Person Änderungen vorbereiten, ohne direkt den gemeinsamen Hauptstand zu verändern.

Beispiel:

```bash
git switch -c feature/board
```

Änderungen speichern:

```bash
git add .
git commit -m "Implement basic board structure"
git push -u origin feature/board
```

Danach auf GitHub einen **Pull Request** erstellen. Teammitglied oder Projektverantwortliche prüfen die Änderungen und führen sie in `main` zusammen.

Wenn ihr GitHub Desktop verwendet, könnt ihr Branch, Commit und Push auch über die grafische Oberfläche ausführen.

---

## 7. Logger – wozu und wie?

Ein Logger protokolliert wichtige Ereignisse. Das hilft beim Finden von Fehlern und macht nachvollziehbar, was während des Spiels passiert.

Beispiele:
- Das Spiel wurde gestartet.
- Ein Spieler hat einen Schuss abgegeben.
- Ein Schiff wurde getroffen oder versenkt.
- Eine Schiffsplatzierung war ungültig.
- Ein unerwarteter Fehler ist aufgetreten.

Wir verwenden dafür am besten Java's eingebautes Paket **`java.util.logging`**. Dafür muss keine zusätzliche Bibliothek installiert werden.

Die Klasse `AppLogger` soll eine zentrale Stelle dafür sein. Andere Klassen können sie verwenden, statt überall unterschiedliche Logger einzurichten.

Beispiel für die spätere Verwendung mit dem Java-Standardlogger:

```java
private static final java.util.logging.Logger LOGGER =
        java.util.logging.Logger.getLogger(Game.class.getName());

LOGGER.info("A game has started.");
LOGGER.warning("Invalid ship placement.");
```

**Bitte beachten:**
- Keine Passwörter oder privaten Daten protokollieren.
- Nicht jeden normalen Mausklick protokollieren – nur hilfreiche Ereignisse.
- Logger-Meldungen ersetzen keine Fehlermeldungen für Spieler.
- Die Logger-Klasse soll keine Spielregeln enthalten.

Die Person, die den Logger übernimmt, sollte zuerst mit dem Team abstimmen, welche Meldungen sinnvoll sind und wie die anderen Klassen den Logger aufrufen.

---

## 8. Tests – was muss geprüft werden?

Mindestens diese Fälle sollen getestet werden:

| Bereich | Test |
|---|---|
| Schiff platzieren | Gültige horizontale Platzierung funktioniert. |
| Schiff platzieren | Gültige vertikale Platzierung funktioniert. |
| Schiff platzieren | Schiff darf nicht über den Spielfeldrand ragen. |
| Schiff platzieren | Zwei Schiffe dürfen sich nicht überlappen. |
| Schießen | Ein Feld mit Schiff wird als Treffer erkannt. |
| Schießen | Ein leeres Feld wird als Wasser erkannt. |
| Schießen | Ein bereits beschossenes Feld darf nicht erneut gewertet werden. |
| Schiff | Ein Schiff gilt erst nach allen nötigen Treffern als versenkt. |
| Spiel | Das Spiel erkennt den Gewinner. |
| Computer | Der Computer schießt nicht zweimal auf dasselbe Feld. |

Tests gehören in `src/test/java`. Wir verwenden JUnit 5; die Bibliothek ist bereits in `pom.xml` eingetragen.

---

## 9. Regeln für unser Repository

- **Nicht direkt auf `main` arbeiten**, wenn ihr an größeren Funktionen arbeitet.
- Für Aufgaben eigene Branches verwenden.
- Kleine, verständliche Commits machen.
- Vor dem Programmieren Schnittstellen absprechen.
- Vor dem Zusammenführen den Code lesen und testen.
- Keine fertigen Änderungen anderer Personen ohne Absprache überschreiben.
- Jede Person muss erklären können, was ihr eigener Code macht.
- Keine Bibliotheken hinzufügen, ohne es im Team abzusprechen.

---

## 10. Aktueller Stand

**Bereits vorhanden:**
- Maven-Projekt mit Java 21.
- JavaFX-Abhängigkeit.
- JUnit 5 für Tests.
- JavaFX-Einstiegspunkt `Main`.
- Leere Grundklassen für Spiellogik und Oberfläche.

**Noch zu implementieren:**
- Spiellogik und Datenverwaltung.
- Schiffsplatzierung und Schussregeln.
- Mensch-gegen-Mensch- und Mensch-gegen-Computer-Modus.
- Startmenü und vollständige Spieloberfläche.
- Logger.
- Tests und abschließende Dokumentation.

Wenn ihr euch nicht sicher seid, wo eine Funktion hingehört, schaut zuerst in Abschnitt 4. Wenn es danach noch unklar ist, besprecht es im Team, bevor ihr eine neue Klasse oder doppelte Funktion erstellt.
