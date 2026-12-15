**Was diese Seite macht**

Diese Seite verwaltet Benutzer-Token: jedes Benutzer-Token gehört zu genau einem Benutzer und enthält die Zugriffs-Token dieses Benutzers.
Die Benutzer-Token werden in zwei Reitern angezeigt, **Aktiv** und **Gelöscht**, eine Zeile pro Token mit dem **Benutzer** und ob das Token derzeit **Verwendbar?** ist.
**Neues Benutzer-Token anlegen** öffnet das Formular für ein neues Token.
Die Aktionen pro Zeile sind Bearbeiten, Kopieren, Löschen, neues Zugriffs-Token erzeugen (Aktualisieren-Symbol) und Zugriffs-Token zurückziehen (Abbrechen-Symbol), soweit sie möglich sind.
Ein Klick auf einen Benutzer zeigt die Details des Tokens mit dem Benutzer, der Historie aller **Zugriffs-Token** (neueste zuerst, jeweils mit Status, Wert und Gültigkeit) und benutzerdefinierten Attributen.

**Was im Hintergrund passiert**

1. Ein Benutzer-Token ist verwendbar, wenn es nicht gelöscht ist und ein aktives Zugriffs-Token hat, das jetzt gültig ist.
2. Wird für ein Token, das noch ein aktives Zugriffs-Token hat, ein neues erzeugt, wird das alte Zugriffs-Token zuerst widerrufen; dafür muss eine Begründung angegeben werden. Das alte Zugriffs-Token bleibt in der Historie sichtbar, als zurückgezogen markiert mit Benutzer, Datum und Begründung.
3. Auch das Zurückziehen eines Zugriffs-Tokens ohne Erzeugen eines neuen erfordert eine Begründung; danach ist das Token nicht mehr verwendbar, bis ein neues Zugriffs-Token erzeugt wird.
4. Ein neues Zugriffs-Token ist ab dem Zeitpunkt seiner Erzeugung gültig, ohne Enddatum.
5. Wird kein Wert für das Zugriffs-Token eingegeben, wird ein neuer zufälliger Wert erzeugt.
6. Das Löschen eines Benutzer-Tokens markiert es nur als gelöscht und verschiebt es in den Reiter **Gelöscht**; gelöschte Token können nicht bearbeitet werden und erhalten keine neuen Zugriffs-Token.
7. Während ein Benutzer-Token bearbeitet, gelöscht oder eines seiner Zugriffs-Token erzeugt oder zurückgezogen wird, ist es gesperrt, damit kein anderer Administrator es gleichzeitig ändern kann.

**Optionen**

* **Benutzer** - der Benutzer, dem das Token gehört; nur aktive und nicht gelöschte Benutzer können ausgewählt werden. Pflichtfeld, das beim Bearbeiten nicht geändert werden kann.
* **Zugriffs-Token** - hier kann ein existierender Zugriffs-Token (Mindestlänge von 16 Zeichen) von einem anderen System eingegeben werden. Wenn das Feld leer gelassen wird, wird ein neuer zufälliger Zugriffs-Token erstellt. Ein bereits vergebener Wert wird abgelehnt. Kann beim Bearbeiten nicht geändert werden.
* **Begründung** - beim Zurückziehen eines Zugriffs-Tokens: warum es zurückgezogen wird. Pflichtfeld.

**Vorher und nachher**

* Es muss mindestens ein aktiver Benutzer existieren; andernfalls zeigt die Seite nur eine Fehlermeldung und eine Schaltfläche **Neuen Benutzer anlegen**.
* Ändern oder leeren Sie beim Kopieren eines Benutzer-Tokens das Zugriffs-Token, da ein bereits vergebener Wert abgelehnt wird.
