**Was diese Seite macht**

Diese Seite zeigt alle Job-Scheduler der Anwendung, mit einem Reiter pro Scheduler, mit ihrem Status sowie allen geplanten Jobs und deren Triggern.
Sie dient dazu, zu prüfen, ob Hintergrund-Jobs wie erwartet laufen.
Die Seite zeigt nur Informationen an - hier kann nichts gestartet, pausiert oder geändert werden.
Gibt es überhaupt keinen Scheduler, zeigt die Seite "Es sind keine Tasks geplant".

**Was im Hintergrund passiert**

1. Wenn ein Scheduler nicht läuft, weist eine Meldung oben in seinem Reiter darauf hin: "Der Scheduler ist im Standby-Modus - es werden keine Jobs ausgeführt!", "Der Scheduler wurde nie gestartet - es werden keine Jobs ausgeführt!" oder "Der Scheduler wurde beendet - es werden keine Jobs mehr ausgeführt!".
2. Wenn alle Threads des Thread Pools in Verwendung sind, wird die Warnung "Der Thread Pool ist voll ausgelastet - weitere Jobs müssen warten und können Aussetzer verursachen!" angezeigt.
3. Jobs, die registriert sind, aber keinen Trigger haben, werden unter **Jobs ohne Trigger** aufgelistet, weil sie nie ausgeführt werden.
4. Wenn der Scheduler Kontext-Einträge hat, werden diese unter **Kontext** aufgelistet.
5. Zeitpunkte werden mit einem Badge angezeigt, das den Abstand zu jetzt angibt ("in ..." oder "vor ..."). Das Badge ist grün, wenn der Zeitpunkt auf der erwarteten Seite von jetzt liegt (z. B. der letzte Aufruf in der Vergangenheit, der nächste Aufruf in der Zukunft), und rot, wenn nicht. Die letzte Auslösung hat ein neutrales graues Badge.
6. Alle Zeitpunkte der Seite werden mit demselben Zeitpunkt verglichen - dem Moment, in dem die Seite erstellt wurde.

**Optionen**

* **Aktualisieren** - lädt die Seite mit dem aktuellen Zustand neu.
* **Scheduler-Status** - "Läuft" (grün), "Standby", "Nicht gestartet" (beide gelb) oder "Beendet" (rot).
* **Läuft seit** - wann der Scheduler gestartet wurde.
* **Zusammenfassung** - die Zusammenfassung, die der Scheduler über sich selbst liefert.
* **Laufende Jobs** - die Jobs, die in diesem Moment laufen, jeweils mit Job-Klasse, Trigger Key, Auslösezeit, **Bisherige Laufzeit**, geplanter und nächster Auslösezeit, Anzahl Wiederholungen, ob gerade eine Wiederherstellung läuft, und Ausführungs-ID.
* **Thread Pool** - wie viele der verfügbaren Threads in Verwendung sind; rot, wenn alle in Verwendung sind.
* **Pausierte Trigger-Gruppen** - die pausierten Trigger-Gruppen. Trigger in diesen Gruppen lösen nicht aus, bis die Gruppe fortgesetzt wird.
* **Registrierte Kalender** - die Kalender, mit denen Auslösezeiten von Triggern ausgeschlossen werden können.
* **Job Listener** - die registrierten Job Listener mit Name und Klasse.

Darunter werden alle geplanten Jobs pro Trigger aufgelistet, jeweils mit folgenden Informationen:

* **Job** / **Trigger** - die Klasse des Jobs und des Triggers.
* **Trigger Key** - der Schlüssel (Gruppe und Name) des Triggers.
* **Trigger-Status** - NORMAL (grün) ist der einzige Status, in dem der Trigger wie konfiguriert auslöst. ERROR (rot) bedeutet, dass der Trigger defekt ist und nicht mehr auslösen wird. PAUSED und BLOCKED (gelb) bedeuten, dass der Trigger vorübergehend nicht auslöst. COMPLETE und NONE (grau) bedeuten, dass nichts mehr zu erwarten ist.
* **Kalender** - der vom Trigger verwendete Kalender, falls vorhanden.
* **Startzeit** / **Endzeit** - wann der Trigger beginnt und, falls festgelegt, endet.
* **Letzter Aufruf** / **Nächster Aufruf** - wann der Trigger zuletzt ausgelöst hat und als Nächstes auslösen wird; "keine", wenn es keinen solchen Zeitpunkt gibt.
* **Kann erneut auslösen** - ob der Trigger überhaupt noch einmal auslösen wird; damit lässt sich ein erschöpfter Trigger von einem pausierten oder defekten unterscheiden, wenn es keinen nächsten Aufruf gibt.
* **Letzte Auslösung** - der letzte Zeitpunkt, zu dem der Trigger auslösen wird; "keine", wenn er unbegrenzt wiederholt wird.
* **Die nächsten Auslösezeiten** - die nächsten fünf Auslösezeiten; der einfachste Weg, zu prüfen, ob z. B. ein Cron-Ausdruck das bedeutet, was er bedeuten soll.
* **Ausführungen** / **Fehler** / **Abgelehnt** - wie oft der Job ausgeführt wurde, fehlgeschlagen ist oder abgelehnt wurde; wird erst angezeigt, nachdem der Job mindestens einmal ausgeführt wurde. **Abgelehnt** wird nur angezeigt, wenn der Wert nicht null ist.
* **Laufzeit** - die minimale, durchschnittliche und maximale Laufzeit der abgeschlossenen Ausführungen in Millisekunden.
* **Die letzten Fehler** - die letzten Fehlschläge des Jobs, der neueste zuerst; nur der neueste wird mit dem vollständigen Stack Trace angezeigt.
* **Verhalten bei Aussetzern** - was der Trigger tut, wenn er eine Auslösezeit verpasst hat.
* **JobData** - die an den Job übergebenen Daten; "keine", wenn es keine gibt.
