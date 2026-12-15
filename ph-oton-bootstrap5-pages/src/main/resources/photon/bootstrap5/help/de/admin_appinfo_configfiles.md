**Was diese Seite macht**

Diese Seite zeigt den Inhalt aller Konfigurationsdateien an, die die Anwendung zur Anzeige registriert hat, mit einem Reiter pro Datei.
Die Beschriftung des Reiters ist der Pfad der Konfigurationsdatei.
Die Seite zeigt nur Informationen an - die Dateien können hier nicht bearbeitet werden.

**Was im Hintergrund passiert**

1. Bei jedem Seitenaufruf wird jede registrierte Datei neu von ihrem Speicherort gelesen, die Seite zeigt also immer den aktuellen Inhalt.
2. Wenn die Anwendung für eine Datei eine Beschreibung angegeben hat, wird diese als Überschrift über dem Inhalt angezeigt.
3. Der Inhalt wird mit Syntaxhervorhebung und Zeilennummern angezeigt und kann in die Zwischenablage kopiert werden.
4. Der Inhalt wird genau so angezeigt, wie er gespeichert ist, einschließlich darin enthaltener Passwörter oder anderer Geheimnisse.
5. Wenn eine registrierte Datei nicht existiert, endet die Beschriftung ihres Reiters mit "(!)" und der Reiter zeigt den Fehler "Die Konfigurationsdatei existiert nicht!".
6. Wenn überhaupt keine Konfigurationsdateien registriert sind, zeigt die Seite "Es sind keine Konfigurationsdateien registriert.".

**Optionen**

* **Aktualisieren** - lädt die Seite neu und liest alle Dateien erneut.
