**Was diese Seite macht**

Diese Seite listet alle in der Anwendung registrierten API-Endpunkte auf, eine Zeile pro Endpunkt, anfangs nach **Ziel-URL** sortiert.
Darunter listet die Tabelle **Callbacks** alle global registrierten API-Callbacks auf, die rund um die Ausführung der Endpunkte aufgerufen werden.
Die Seite zeigt nur Informationen an und erlaubt keine Änderungen.

**Optionen**

* **Verb** - die HTTP-Methode des Endpunkts (z. B. GET oder POST).
* **Ziel-URL** - der Pfad des Endpunkts, einschließlich allfälliger Pfadvariablen.
* **Factory** - die technische Darstellung der Factory, die für jeden Aufruf das ausführende Objekt erzeugt.
* **Header** - die Namen der HTTP-Header, die eine Anfrage enthalten muss.
* **Parameter** - die Namen der Anfrageparameter, die eine Anfrage enthalten muss.
* **MIME Typen** - die MIME-Typen, die für die an den Endpunkt gesendeten Daten erlaubt sind.
* **Filter?** - ob der Endpunkt einen Ausführungsfilter hat, der entscheidet, ob ein Aufruf überhaupt ausgeführt wird.
* **Exception?** - ob der Endpunkt einen eigenen Exception-Mapper hat, der Fehler in eine Antwort umwandelt.
* **Typ** - die Art des Callbacks: `Exception` (wird aufgerufen, wenn ein API-Aufruf fehlschlägt), `BeforeExecution` und `AfterExecution` (werden vor bzw. nach jeder Ausführung aufgerufen) oder `LongRunningExecution` (wird aufgerufen, wenn eine Ausführung länger als das konfigurierte Limit dauert).
* **Callback** - die technische Darstellung des Callbacks.
