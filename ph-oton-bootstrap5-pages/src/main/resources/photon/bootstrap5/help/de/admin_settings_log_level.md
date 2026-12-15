**Was diese Seite macht**

Diese Seite ändert das Root-Log-Level des zugrundeliegenden Log4J 2.x Loggings, während die Anwendung läuft.
Sie zeigt das **Derzeitiges Log-Level** und lässt Sie ein **Neues Log-Level** auswählen; **Log-Level ändern** übernimmt es.
Ist Log4J 2.x nicht verfügbar, zeigt die Seite nur die Warnung "Log4J2 ist nicht im Classpath".

**Was im Hintergrund passiert**

1. Das neue Level wird als Root-Log-Level gesetzt und überschreibt alle benutzerdefinierten Log-Levels.
2. Die Einstellung gilt nur für die Laufzeit des Programms; nach einem Neustart gilt wieder die Logging-Konfiguration.
3. Die Änderung wird vorher und nachher geloggt, und es wird ein Audit-Eintrag mit dem alten und dem neuen Level geschrieben.
4. Ist das ausgewählte Level gleich dem derzeitigen, wird nichts geändert, und eine Meldung weist darauf hin.

**Optionen**

* **Neues Log-Level** - eines von OFF, FATAL, ERROR, WARN, INFO, DEBUG, TRACE oder ALL, jeweils mit seinem Zahlenwert. Pflichtfeld. Von OFF (es wird nichts geloggt) bis ALL (es wird alles geloggt) loggt jedes Level mehr als das vorherige.
