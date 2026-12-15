**Was diese Seite macht**

Diese Seite listet alle lang laufenden Jobs der Anwendung auf - die aktuell laufenden sowie die gespeicherten Ergebnisse der beendeten - eine Zeile pro Job, anfangs nach **Startzeit** sortiert, die neuesten zuerst.
Klicken Sie auf die Beschreibung eines Jobs, um seine Details einschließlich seines Ergebnisses anzuzeigen.
Ergebnisse beendeter Jobs können einzeln oder alle auf einmal gelöscht werden.

**Was im Hintergrund passiert**

1. Lang laufende Jobs sind Aufgaben, die die Anwendung im Hintergrund ausführt; wenn ein Job beendet ist, werden seine Daten und sein Ergebnis gespeichert und bleiben hier aufgelistet, bis sie gelöscht werden.
2. Für einen laufenden Job wird die bisherige Dauer angezeigt, **Endzeit** und **Erfolg?** bleiben leer.
3. Je nach Job ist das Ergebnis ein Text, ein Link, eine Datei oder XML- bzw. JSON-Daten. XML und JSON werden als Quelltext angezeigt. Bei einer Datei werden der absolute Pfad und die Dateigröße angezeigt, oder die Warnung "Die Datei existiert nicht (mehr).", wenn die Datei nicht mehr vorhanden ist.
4. Beim Löschen eines Ergebnisses werden nur die gespeicherten Job-Daten entfernt. Eine Ergebnisdatei auf der Festplatte wird nicht gelöscht.
5. Ein laufender Job hat noch kein Ergebnis und kann daher nicht gelöscht werden.

**Optionen**

* **Aktualisieren** - lädt die Liste neu.
* **Alle löschen** - löscht alle gespeicherten Ergebnisse beendeter Jobs auf einmal, ohne weitere Rückfrage; laufende Jobs sind davon nicht betroffen. Die Schaltfläche ist deaktiviert, wenn keine gespeicherten Ergebnisse vorhanden sind.
* **Löschen** - wird in den Details eines beendeten Jobs angezeigt; fragt "Soll das Ergebnis des Jobs '...' wirklich gelöscht werden?" und löscht das Ergebnis nach Bestätigung mit **Ja**.
* **Beschreibung** - die Beschreibung des Jobs; der Link öffnet seine Details.
* **Job-Typ** - der technische Typ des Jobs.
* **Status** - "Läuft" oder "Beendet".
* **Startzeit** / **Endzeit** - wann der Job gestartet und beendet wurde.
* **Dauer** - wie lange der Job gelaufen ist, in ISO-8601-Schreibweise (z. B. PT1M30S für 1 Minute und 30 Sekunden); in den Details eines laufenden Jobs heißt sie **Bisherige Dauer**.
* **Benutzer** - der Benutzer, der den Job gestartet hat.
* **Erfolg?** - ob der Job erfolgreich beendet wurde.
* **Ergebnistyp** und **Ergebnis** - werden in den Details eines beendeten Jobs angezeigt, der ein Ergebnis hat.
