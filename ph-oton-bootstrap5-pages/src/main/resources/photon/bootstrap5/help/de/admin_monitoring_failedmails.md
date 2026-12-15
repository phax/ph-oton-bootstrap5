**Was diese Seite macht**

Diese Seite listet alle E-Mails auf, die nicht versendet werden konnten, eine Zeile pro E-Mail, und erlaubt es, sie anzusehen, erneut zu versenden und zu löschen.
Die Liste zeigt **ID**, **Fehler-Datum**, **SMTP-Einstellungen**, **Betreff** und **Fehlermeldung**, die neuesten zuerst.
Ein Klick auf die ID zeigt die Details eines E-Mails.

Die Details zeigen die verwendeten SMTP-Einstellungen, das ursprüngliche **Sendedatum**, den **E-Mail Typ**, Absender und Empfänger, **Betreff**, **Inhalt**, **Beilagen** und die **Fehlermeldung**, zusammen mit einer Tabelle der Fehler pro Empfänger (**Empfängeradresse**, **Adresse gültig**, **Fehlermeldung**), sofern bekannt.

**Optionen**

* **Alle erneut versenden** - stellt alle nicht versendeten E-Mails wieder in die Versandwarteschlange, jedes mit den SMTP-Einstellungen, mit denen es ursprünglich versendet wurde.
* **Alle erneut versenden (mit aktuellen SMTP-Einstellungen)** - dasselbe, aber alle E-Mails werden mit den aktuellen Standard-SMTP-Einstellungen versendet.
* **Alle löschen** - entfernt alle nicht versendeten E-Mails aus der Liste.
* **SMTP-Einstellungen** - öffnet die Seite mit den SMTP-Einstellungen, sofern diese Seite im Menü enthalten ist.
* In den Details: **Erneut versenden**, **Erneut versenden (mit aktuellen SMTP-Einstellungen)** und **Löschen** machen dasselbe für das einzelne E-Mail. Das Löschen eines einzelnen E-Mails muss bestätigt werden.

Die "Alle"-Schaltflächen sind deaktiviert, wenn die Liste leer ist.

**Was im Hintergrund passiert**

1. Beim erneuten Versenden wird das E-Mail aus dieser Liste entfernt und wieder zum Versand eingereiht.
2. "Alle erneut versenden" und "Alle löschen" werden sofort ausgeführt, ohne Sicherheitsabfrage.
3. E-Mails können nicht bearbeitet werden.

**Vorher und nachher**

* Wenn der Fehler durch falsche SMTP-Einstellungen verursacht wurde, korrigieren Sie diese zuerst auf der Seite mit den SMTP-Einstellungen und verwenden Sie dann eine der Schaltflächen "(mit aktuellen SMTP-Einstellungen)".
