**Was diese Seite macht**

Diese Seite listet die Ergebnisse aller System-Migrationen auf, eine Zeile pro Ausführung, mit der **ID** der Migration, dem **Datum** der Ausführung, **Erfolg?** und bei fehlgeschlagenen Ausführungen der **Fehlermeldung**.
Die neuesten Ausführungen werden zuerst angezeigt.
Die Seite ist schreibgeschützt; **Aktualisieren** lädt die Liste neu.

**Was im Hintergrund passiert**

1. Eine System-Migration ist ein einmaliger Schritt, den die Anwendung ausführt, und wird durch ihre ID gekennzeichnet.
2. Die Anwendung führt eine Migration nur aus, wenn sie noch nicht erfolgreich ausgeführt wurde. Eine fehlgeschlagene Migration wird daher beim nächsten Mal, wenn die Anwendung sie ausführt, erneut versucht und erscheint dann mehrfach in der Liste.
3. Die Fehlermeldung einer fehlgeschlagenen Migration wird zusätzlich ins Log geschrieben.
