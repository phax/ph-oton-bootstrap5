**Was diese Seite macht**

Diese Seite sendet eine HTTP- oder HTTPS-Anfrage vom Anwendungsserver an eine beliebige URI und zeigt die Antwort an.
Sie hilft, Probleme mit der Netzwerkverbindung zu finden, etwa blockierende Firewalls, Proxy-Einstellungen oder TLS-Probleme, und zwar aus Sicht des Servers, nicht Ihres Browsers.

**Was im Hintergrund passiert**

1. Die Anfrage wird mit den HTTP-Client-Einstellungen der gewählten Konfiguration gesendet. Es werden kein Request-Body und keine zusätzlichen Request-Header gesendet.
2. Die Anfrage und ihr Ergebnis werden in das Server-Log geschrieben.
3. Die Seite zeigt die URI, die verwendete Konfiguration und ein Kennzeichen "Erfolg" oder "Fehler", gefolgt von der Dauer der Anfrage in Millisekunden.
4. Antwortet der Server mit einem Statuscode unter 300 und einem Response-Body, werden Protokollversion, Statuscode, Reason Phrase, der verwendete Zeichensatz, eine Tabelle aller HTTP-Header der Antwort und der Response-Body angezeigt. Der Zeichensatz wird aus dem `Content-Type` der Antwort übernommen, sonst wird UTF-8 verwendet.
5. Antwortet der Server mit einem Statuscode von 300 oder höher oder schlägt die Verbindung fehl, lautet das Ergebnis "Fehler" und das Textfeld zeigt statt des Response-Bodys die technischen Details des Fehlers.

**Optionen**

* **Zu verwendende Konfiguration** - die HTTP-Client-Konfiguration. "System default settings" ist immer verfügbar; die Anwendung kann weitere Konfigurationen registrieren. Pflichtfeld.
* **HTTP-Methode** - die zu verwendende HTTP-Methode. Alle üblichen Methoden außer `CONNECT` stehen zur Auswahl. Standard ist `GET`. Pflichtfeld.
* **Abzufragende URI** - die vollständige abzufragende URI. Sie muss mit `http://` oder `https://` beginnen. Pflichtfeld.
* **Jetzt abfragen** - sendet die Anfrage.
