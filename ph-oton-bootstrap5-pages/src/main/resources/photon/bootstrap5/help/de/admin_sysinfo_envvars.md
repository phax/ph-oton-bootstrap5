**Was diese Seite macht**

Diese Seite listet alle Umgebungsvariablen des Betriebssystems für den Prozess des Anwendungsservers auf, eine Zeile pro Variable, in einer Tabelle, die sortiert und gefiltert werden kann.
Sie dient nur zur Anzeige.

**Was im Hintergrund passiert**

1. Die Umgebungsvariablen werden beim Anzeigen der Seite gelesen.
2. Der Wert jeder Variable, deren Name mit `secret_` beginnt (unabhängig von Groß- und Kleinschreibung), wird nicht angezeigt; stattdessen erscheint "*versteckt*".

**Optionen**

* **Name** - der Name der Umgebungsvariable. Die Tabelle ist anfangs nach dieser Spalte sortiert.
* **Wert** - der Wert der Umgebungsvariable.
