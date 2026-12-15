**Was diese Seite macht**

Diese Seite listet alle in der Anwendung registrierten AJAX-Funktionen auf, eine Zeile pro Funktion, anfangs nach **ID** sortiert.
Darunter listet die Tabelle **Callbacks** alle global registrierten AJAX-Callbacks auf, die rund um die Ausführung der AJAX-Funktionen aufgerufen werden.
Die Seite zeigt nur Informationen an und erlaubt keine Änderungen.

**Optionen**

* **ID** - der Name, unter dem die AJAX-Funktion registriert ist.
* **Factory** - die technische Darstellung der Factory, die für jeden Aufruf das ausführende Objekt erzeugt.
* **Ziel-URL** - die URL, unter der die AJAX-Funktion aufgerufen werden kann.
* **Typ** - die Art des Callbacks: `Exception` (wird aufgerufen, wenn eine AJAX-Funktion fehlschlägt), `BeforeExecution` und `AfterExecution` (werden vor bzw. nach jeder Ausführung aufgerufen) oder `LongRunningExecution` (wird aufgerufen, wenn eine Ausführung länger als das konfigurierte Limit dauert).
* **Callback** - die technische Darstellung des Callbacks.
