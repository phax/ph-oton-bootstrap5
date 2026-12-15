**Was diese Seite macht**

Diese Seite verwaltet die Benutzer, die sich an dieser Anwendung anmelden können.
Die Benutzer werden in drei Reitern angezeigt: **Aktive Benutzer** (aktiv und nicht gelöscht), **Deaktivierte Benutzer** (nicht gelöscht, aber nicht aktiv) und **Gelöschte Benutzer**.
Jede Zeile zeigt den **Name**, die **E-Mail**, die **Benutzergruppen** und das Datum des **Letzter Login**; eine Spalte **Benutzername** wird nur angezeigt, wenn die Anwendung einen von der E-Mail-Adresse getrennten Benutzernamen verwendet.
**Neuen Benutzer anlegen** öffnet das Formular für einen neuen Benutzer.
Die Aktionen pro Zeile sind Bearbeiten, Kopieren, Passwort zurücksetzen (Schlüssel-Symbol), Löschen und Wiederherstellen, soweit sie für den jeweiligen Benutzer möglich sind.
Ein Klick auf einen Namen zeigt die Details des Benutzers, unter anderem Anlage- und Änderungsdatum, die Login-Anzahl, die Anzahl fehlgeschlagener Logins, den Passwort Hash-Algorithmus, die Benutzergruppen, die Rollen, benutzerdefinierte Attribute und die gespeicherten Benutzereinstellungen.

**Was im Hintergrund passiert**

1. Ein Benutzer erhält die Rollen aller Benutzergruppen, denen er angehört; die Detailansicht listet diese Rollen auf.
2. Das Löschen eines Benutzers markiert ihn nur als gelöscht: der Benutzer bleibt im Reiter **Gelöschte Benutzer** und kann wiederhergestellt werden.
3. Gelöschte Benutzer können nicht bearbeitet werden, und ihr Passwort kann nicht zurückgesetzt werden.
4. Der eingebaute Administrator-Benutzer kann nicht gelöscht werden; beim Bearbeiten werden **Aktiv?** und die Benutzergruppen angezeigt, können aber nicht geändert werden.
5. Während ein Benutzer bearbeitet, gelöscht, wiederhergestellt oder sein Passwort zurückgesetzt wird, ist er gesperrt, damit kein anderer Administrator ihn gleichzeitig ändern kann.
6. Wird die E-Mail-Adresse als Benutzername verwendet, ändert eine Änderung der E-Mail-Adresse auch den Namen für die Anmeldung.

**Optionen**

* **Benutzername** - der Name für die Anmeldung; wird nur angezeigt, wenn die Anwendung einen von der E-Mail-Adresse getrennten Benutzernamen verwendet. Pflichtfeld mit begrenzter Länge, das von keinem anderen Benutzer verwendet werden darf.
* **Vorname** - optional.
* **Nachname** - standardmäßig ein Pflichtfeld.
* **E-Mail-Adresse** - standardmäßig ein Pflichtfeld; muss eine gültige E-Mail-Adresse sein, die (ohne Beachtung der Groß- und Kleinschreibung) noch von keinem anderen Benutzer verwendet wird; die Länge ist begrenzt.
* **Passwort** und **Passwort (Bestätigung)** - werden nur beim Anlegen oder Kopieren eines Benutzers angezeigt. Beide Eingaben müssen übereinstimmen. Definiert die Anwendung Passwortregeln, werden diese unter dem Feld angezeigt, und das Passwort muss sie erfüllen.
* **Aktiv?** - nur aktive Benutzer werden unter **Aktive Benutzer** angezeigt. Neue Benutzer sind standardmäßig aktiv.
* **Beschreibung** - freier Text, optional.
* **Benutzergruppen** - es muss mindestens eine Benutzergruppe ausgewählt werden.

**Vorher und nachher**

* Legen Sie die Benutzergruppen (und deren Rollen) auf der Seite der Benutzergruppen an, bevor Sie Benutzer anlegen.
* Um das Passwort eines bestehenden Benutzers zu ändern, verwenden Sie die Aktion Passwort zurücksetzen (Schlüssel-Symbol) in der Liste; das Bearbeitungsformular enthält kein Passwort.
* Kopieren legt einen neuen Benutzer an, der mit den Daten des ausgewählten Benutzers vorbelegt ist; dafür ist eine andere E-Mail-Adresse nötig.
