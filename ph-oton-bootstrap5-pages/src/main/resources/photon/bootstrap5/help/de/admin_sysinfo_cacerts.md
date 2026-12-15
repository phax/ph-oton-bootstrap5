**Was diese Seite macht**

Diese Seite zeigt die vertrauenswürdigen Zertifikate der Java-Truststore-Dateien, die der Anwendungsserver finden kann.
Sie dient nur zur Anzeige.

**Was im Hintergrund passiert**

1. Bis zu drei Dateipfade werden in dieser Reihenfolge geprüft: die Datei aus der System-Eigenschaft `javax.net.ssl.trustStore` (nur wenn sie gesetzt ist), `<java.home>/lib/security/cacerts` und `<java.home>/jre/lib/security/cacerts`.
2. Jeder Pfad wird als "Prüfe Datei" mit dem absoluten Pfad aufgelistet.
3. Existiert die Datei nicht, erscheint "Die Datei existiert nicht"; existiert sie, kann aber nicht gelesen werden, erscheint "Die Datei existiert, kann aber nicht gelesen werden".
4. Andernfalls wird die Datei als JKS-Keystore mit dem Standard-Passwort `changeit` geladen. Schlägt das Laden fehl, werden "Fehler beim Laden des Key Stores" und der Grund angezeigt.
5. Für eine geladene Datei wird jeder Eintrag als Zeile einer Tabelle angezeigt, die sortiert und gefiltert werden kann.

**Optionen**

* **Alias** - der Name des Eintrags im Truststore.
* **Subject** - der Inhaber (Subject) des Zertifikats. Die Tabelle ist anfangs nach dieser Spalte sortiert.
* **Root-Zertifikat?** - ob Subject und Aussteller identisch sind. Bei anderen Zertifikaten wird zusätzlich der Aussteller angezeigt.
* **Gültig ab** / **Gültig bis** - der Gültigkeitszeitraum des Zertifikats.

Einträge, die keine vertrauenswürdigen Zertifikate oder keine X.509-Zertifikate sind, werden entsprechend gekennzeichnet, statt die Details anzuzeigen.
