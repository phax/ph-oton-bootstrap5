**Was diese Seite macht**

Diese Seite prüft, ob TCP-Ports eines entfernten Hosts vom Anwendungsserver aus erreichbar sind.
Es können nur TCP-Ports geprüft werden.

**Was im Hintergrund passiert**

1. Für jeden Port wird vom Server aus eine TCP-Verbindung zum Host mit einem Timeout von 3 Sekunden geöffnet und wieder geschlossen. Es werden keine Daten gesendet.
2. Proxy-Server werden für die Prüfung nicht verwendet.
3. Einträge im Port-Feld, die keine positiven Zahlen sind, werden ignoriert.
4. Das Ergebnis erscheint unter "Überprüfungsergebnisse", eine Zeile pro Port, als "Status von" `host:port` gefolgt vom Status.

**Optionen**

* **Hostname** - der zu prüfende Hostname oder die IP-Adresse. Pflichtfeld.
* **Port Nummer(n)** - eine oder mehrere Port-Nummern, durch Leerzeichen getrennt. Mindestens eine ist erforderlich.
* **Prüfe Ports** - führt die Prüfung aus.

Der Status ist einer der folgenden:

* `PORT_IS_OPEN` (grün) - die Verbindung wurde hergestellt.
* `PORT_IS_CLOSED` - der Host hat die Verbindung abgelehnt.
* `HOST_NOT_EXISTING` - der Hostname konnte nicht aufgelöst werden.
* `CONNECTION_TIMEOUT` - keine Verbindung innerhalb von 3 Sekunden.
* `GENERIC_IO_ERROR` - ein anderer Netzwerkfehler.
