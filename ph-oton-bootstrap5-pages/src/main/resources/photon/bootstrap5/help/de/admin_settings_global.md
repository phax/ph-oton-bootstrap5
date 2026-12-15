**Was diese Seite macht**

Diese Seite zeigt globale Einstellungen der laufenden Anwendung in zwei Reitern.
Im Reiter **Globale Einstellungen** können Sie den **Debug-Modus** und den **Produktions-Modus** ein- oder ausschalten; **Speichern** übernimmt die Änderung.
Der Reiter **E-Mail Standard Einstellungen** ist schreibgeschützt und zeigt die globalen Standardwerte für den E-Mail-Versand: **E-Mail Queue Länge**, **Maximal versendete Mails**, **SSL**, **STARTTLS**, **Verbindungs-Timeout** und **Socket-Timeout** (beide in Millisekunden) sowie die registrierten **ConnectionListener**- und **EmailDataTransportListener**-Objekte (**keiner**, wenn keine vorhanden sind).

**Was im Hintergrund passiert**

1. Die Änderungen wirken sofort in der laufenden Anwendung.
2. Sie werden nur im Speicher gehalten und von dieser Seite nicht gespeichert; nach einem Neustart gilt wieder die Konfiguration der Anwendung.
3. Das Einschalten des **Produktions-Modus** schaltet den **Debug-Modus** immer aus, auch wenn beide Kontrollkästchen angehakt sind.

**Optionen**

* **Debug-Modus** - schaltet den Debug-Modus der Anwendung ein oder aus.
* **Produktions-Modus** - schaltet den Produktions-Modus der Anwendung ein oder aus.
