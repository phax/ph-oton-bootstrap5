**Was diese Seite macht**

Diese Seite zeigt eine Momentaufnahme aller Threads der Java Virtual Machine mit ihren aktuellen Stacktraces.
Sie dient nur zur Anzeige; laden Sie die Seite neu, um eine neue Momentaufnahme zu erstellen.

**Was im Hintergrund passiert**

1. Alle Threads und ihre Stacktraces werden beim Anzeigen der Seite erfasst.
2. Die Überschrift zeigt die Gesamtzahl der Threads, die minimale, normale und maximale Thread-Priorität sowie Datum und Uhrzeit der Momentaufnahme.
3. Die Tabelle wird vollständig im Browser sortiert und gefiltert, damit die Seite auch bei stark ausgelastetem Server benutzbar bleibt.

**Optionen**

* **ID** - die Thread-ID. Die Tabelle ist anfangs nach dieser Spalte sortiert.
* **Gruppe** - die Thread-Gruppe einschließlich aller übergeordneten Gruppen, getrennt durch `/`.
* **Name** - der Name des Threads.
* **Prio** - die Priorität des Threads.
* **Status** - der Zustand des Threads, zum Beispiel `RUNNABLE`, `WAITING` oder `BLOCKED`.
* **Stacktrace** - der aktuelle Stacktrace des Threads. Nach dieser Spalte kann nicht sortiert werden.
