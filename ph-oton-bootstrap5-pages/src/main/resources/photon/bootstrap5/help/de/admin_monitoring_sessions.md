**Was diese Seite macht**

Diese Seite listet alle Sessions auf, die derzeit in der Anwendung existieren, eine Zeile pro Session, mit **ID**, der Anzahl der **Attribute** und dem Zeitpunkt **Letzter Zugriff**.
Die zuletzt verwendeten Sessions werden zuerst angezeigt, und Ihre eigene Session ist mit " [ich]" markiert.
Ein Klick auf eine Session-ID zeigt deren Details.

Die Details zeigen die **Kontext ID** und ob es sich um **Meine Session?** handelt, **Kontext gültig?**, **Kontext in Zerstörung?** und **Kontext zerstört?**, sowie die Anzahl der **Attribute**.
Bei Web-Sessions werden außerdem **Erstellungszeit**, **Letzter Zugriff**, **Session-Alter**, **Session Timeout**, **Geplanter Ablauf** und **Neue Session?** angezeigt.
Darunter listet eine Tabelle alle in der Session gespeicherten Attribute mit Typ und Wert auf.

**Optionen**

* **Aktualisieren** - lädt die Liste neu, in den Details die aktuelle Session.
* **Zurück zur Übersicht** - kehrt von den Details zur Liste zurück.

**Was im Hintergrund passiert**

1. Der geplante Ablauf ist der letzte Zugriff plus das Session Timeout; eine Session, die bis dahin nicht verwendet wird, läuft ab.
2. Sessions werden nur angezeigt; sie können auf dieser Seite weder bearbeitet noch beendet werden.
