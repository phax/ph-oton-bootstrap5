**Was diese Seite macht**

Diese Seite listet alle derzeit angemeldeten Benutzer auf, eine Zeile pro Anmeldung, mit **Benutzername**, **Anmeldezeit** und **Letzter Zugriff**.
Die neuesten Anmeldungen werden zuerst angezeigt.
Ein Klick auf den Benutzernamen zeigt die **Details des angemeldeten Benutzers**: **Benutzer-ID**, **Benutzername**, **Anmeldezeit**, **Letzter Zugriff**, die **Abmeldezeit**, sofern vorhanden, und die **Session-ID**.
Sind zur Anmeldung benutzerdefinierte Attribute gespeichert, werden sie unter **Attribute** mit **Name** und **Wert** aufgelistet.

**Optionen**

* Das Schlüssel-Symbol in der Spalte **Aktionen** ("Benutzer ... abmelden") meldet den Benutzer nach einer Sicherheitsabfrage ab.
* **Aktualisieren** - lädt die Liste neu.

**Was im Hintergrund passiert**

1. Beim Abmelden eines Benutzers wird dessen Session beendet, wodurch die Anmeldung endet. Der Benutzer muss sich erneut anmelden.
2. Das Abmelden wird nicht angeboten für Administratoren, für deaktivierte oder gelöschte Benutzer und für Ihre eigene Anmeldung.
3. War der Benutzer nicht mehr angemeldet, wird statt der Erfolgsmeldung eine Fehlermeldung angezeigt.
4. Anmeldungen können nicht bearbeitet werden.
