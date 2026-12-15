**Was diese Seite macht**

Diese Seite zeigt, wie die CSS- und JS-Ressourcen der Seiten ausgeliefert werden, und listet alle bisher erstellten Ressourcen-Bündel auf.
Ein Ressourcen-Bündel fasst mehrere CSS- oder JS-Dateien zu einer einzigen Datei zusammen, damit eine Seite weniger Anfragen benötigt.
Außerdem können Sie hier den Ressourcen-Cache und das Zusammenführen von CSS und JS zur Laufzeit ein- und ausschalten.

**Was im Hintergrund passiert**

1. **ResourceBundleServlet registriert** zeigt, ob das Servlet, das die Ressourcen-Bündel ausliefert, in der Webanwendung registriert ist. Nur in diesem Fall werden die Schaltflächen zum Ändern der Einstellungen angezeigt.
2. Wenn das Zusammenführen von CSS oder JS aktiviert ist, werden die externen CSS- bzw. JS-Dateien jeder Seite zu Ressourcen-Bündeln zusammengefasst, die dann in der Tabelle darunter erscheinen.
3. **Cache aktiv** bezieht sich auf einen globalen Cache der CSS- und JS-Ressourcen, der vermeidet, deren Hashwerte immer wieder neu zu berechnen.
4. Die mit den Schaltflächen vorgenommenen Änderungen werden nur im Speicher gehalten. Nach einem Neustart der Anwendung gelten wieder die Standardwerte: das Zusammenführen ist im Produktionsmodus aktiviert, der Cache ist aktiviert, sofern die Anwendung nicht im Debug-Modus läuft.
5. Im Debug-Modus listet eine zusätzliche Tabelle **Resource bundle directory listing** alle Dateien im Verzeichnis der Ressourcen-Bündel auf; **Active?** zeigt, ob eine Datei zu einem der Anwendung bekannten Bündel gehört.

**Optionen**

* **Aktualisieren** - lädt die Seite mit dem aktuellen Zustand neu.
* **Aktivieren** / **Deaktivieren** - schaltet die jeweilige Einstellung um; eine Erfolgsmeldung bestätigt den neuen Zustand, z. B. "Der Cache ist jetzt aktiviert" oder "Das Zusammenführen von CSS ist jetzt deaktiviert".
* **ID** - die ID des Ressourcen-Bündels.
* **Datum** - wann das Ressourcen-Bündel erstellt wurde.
* **Resourcen** - die Pfade aller im Ressourcen-Bündel enthaltenen Dateien.
* **Cond Comment** - der Conditional Comment, in den das Bündel eingebettet ist, falls vorhanden.
* **CSS Medien** - die CSS-Medien, für die das Bündel gilt, falls vorhanden.
