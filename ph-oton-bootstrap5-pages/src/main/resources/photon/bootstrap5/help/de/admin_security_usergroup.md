**Was diese Seite macht**

Diese Seite verwaltet die Benutzergruppen, die Benutzer mit Rollen verbinden.
Die Benutzergruppen werden in zwei Reitern angezeigt: **Aktive Benutzergruppen** und **Gelöschte Benutzergruppen**.
Jede Zeile zeigt den **Name** und ob die Gruppe **Verwendet?** wird, das heißt, ob ihr mindestens ein Benutzer zugeordnet ist.
**Neue Benutzergruppe anlegen** öffnet das Formular für eine neue Benutzergruppe; die Aktionen pro Zeile sind Bearbeiten, Löschen und Wiederherstellen, soweit sie möglich sind.
Ein Klick auf einen Namen zeigt die Details der Benutzergruppe mit Beschreibung, Benutzern, Rollen und benutzerdefinierten Attributen.

**Was im Hintergrund passiert**

1. Jeder Benutzer einer Benutzergruppe erhält alle Rollen dieser Gruppe; Rollen gelöschter Benutzergruppen werden nicht gewährt.
2. Das Löschen einer Benutzergruppe markiert sie nur als gelöscht: sie wandert in den Reiter **Gelöschte Benutzergruppen** und kann wiederhergestellt werden.
3. Eine Benutzergruppe kann nur gelöscht werden, wenn ihr kein Benutzer zugeordnet ist; die eingebaute Administratoren-Benutzergruppe kann nie gelöscht werden.
4. Während eine Benutzergruppe bearbeitet, gelöscht oder wiederhergestellt wird, ist sie gesperrt, damit kein anderer Administrator sie gleichzeitig ändern kann.

**Optionen**

* **Name** - Pflichtfeld.
* **Beschreibung** - freier Text, optional.
* **Rollen** - es muss mindestens eine Rolle ausgewählt werden.

**Vorher und nachher**

* Benutzer werden auf der Seite der Benutzer einer Benutzergruppe zugeordnet, nicht hier.
* Um eine Benutzergruppe zu löschen, entfernen Sie zuerst auf der Seite der Benutzer alle Benutzer aus ihr.
