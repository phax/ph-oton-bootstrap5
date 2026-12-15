**Was diese Seite macht**

Diese Seite verwaltet benannte SMTP-Einstellungen, also die Mail-Server, über die die Anwendung E-Mails versenden kann.
Jede Zeile zeigt den **Name**, den **Host-Name** (mit dem Port, falls einer gesetzt ist) und den **Benutzername**.
**Neue SMTP-Einstellungen anlegen** öffnet das Formular für neue Einstellungen; die Aktionen pro Zeile sind Bearbeiten, Löschen und Test-E-Mail senden.
Hat die Anwendung die Seite der ungesendeten E-Mails, führt eine Schaltfläche dorthin.
Ein Klick auf einen Namen zeigt die Details der Einstellungen; ein gespeichertes Passwort wird nur als `***` angezeigt.
Beim Bearbeiten ist das Passwortfeld immer leer; lassen Sie es leer, um das gespeicherte Passwort zu behalten.

**Was im Hintergrund passiert**

1. Die Standard-SMTP-Einstellungen (ID `default`) können nicht gelöscht werden.
2. Eine Test-E-Mail wird nicht direkt versendet: sie wird an die Mail-Warteschlange der Anwendung übergeben, und die Seite meldet "Die Test-Nachricht wurde zum Versand übermittelt."
3. Während SMTP-Einstellungen bearbeitet, gelöscht oder für eine Test-E-Mail verwendet werden, sind sie gesperrt, damit kein anderer Administrator sie gleichzeitig ändern kann.

**Optionen**

* **Name** - ein Name für diese Einstellungen. Pflichtfeld.
* **Host** - Name oder IP-Adresse des SMTP-Servers. Pflichtfeld.
* **Port** - der Port des SMTP-Servers. Pflichtfeld; muss eine gültige Port-Nummer sein.
* **Benutzername** und **Passwort** - die Zugangsdaten für den SMTP-Server, falls er welche verlangt.
* **Zeichensatz** - der für die E-Mails verwendete Zeichensatz. Pflichtfeld.
* **Verwende SSL?** und **Verwende STARTTLS?** - ob die Verbindung mit SSL oder STARTTLS gesichert wird. Bei neuen Einstellungen sind die globalen E-Mail-Standardwerte vorausgewählt.
* **Verbindungs-Timeout (ms)** und **Sende-Timeout (ms)** - Timeouts in Millisekunden, 0 oder größer. Bei neuen Einstellungen sind die globalen E-Mail-Standardwerte vorbelegt.
* **SMTP Debug** - das Debugging der SMTP-Kommunikation aktivieren.

Für eine Test-E-Mail:

* **Absender** und **Empfänger** - gültige E-Mail-Adressen. Pflichtfelder.
* **Betreff** und **Inhalt** - der Inhalt der Test-E-Mail; mit einem Standardtext vorbelegt. Pflichtfelder.

**Vorher und nachher**

* Prüfen Sie neue oder geänderte Einstellungen mit einer Test-E-Mail.
* Kommt eine Test-E-Mail nicht an, prüfen Sie die Seite der ungesendeten E-Mails.
* Die globalen E-Mail-Standardwerte werden auf der Seite der globalen Einstellungen angezeigt.
