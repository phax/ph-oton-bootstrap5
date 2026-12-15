**Was diese Seite macht**

Diese Seite zeigt ausgewählte Laufzeit-Informationen über den Anwendungsserver sowie alle Java-System-Eigenschaften.
Sie dient nur zur Anzeige.

**Was im Hintergrund passiert**

1. Alle Werte werden beim Anzeigen der Seite ermittelt.
2. In der Liste aller System-Eigenschaften wird der Wert einer Eigenschaft, deren Name auf `.path` oder `.dirs` endet, am Pfad-Trennzeichen aufgeteilt und ein Eintrag pro Zeile angezeigt.

**Optionen**

Der Abschnitt "Spezielle System-Eigenschaften:" enthält:

* **Betriebssystem**, **Anzahl Prozessoren**, **System-Zeichensatz** und **System-Sprache**.
* **Freier Speicher**, **Max Speicher** und **Totaler Speicher** - der Speicher der Java Virtual Machine, in Bytes und in einer lesbaren Einheit.
* **Context Classloader** und **System Classloader**.
* **Datenverzeichnis** - das Verzeichnis, in dem die Anwendung ihre Daten ablegt, mit gesamtem, freiem und verwendbarem Speicherplatz.
* **WebApp-Verzeichnis** - das Verzeichnis der Web-Anwendung, mit gesamtem, freiem und verwendbarem Speicherplatz. Existiert es nicht, werden "Kein Verzeichnis" und der Pfad angezeigt.
* **Startzeit der Anwendung** und **Uptime** - die Uptime wird als ISO-8601-Dauer angezeigt (zum Beispiel `PT2H30M`).
* **JCE Unlimited Strength Policy** - ob Kryptographie ohne Stärkebeschränkung verfügbar ist.
* **Endorsed Verzeichnis** und **Extension Verzeichnis** - nur angezeigt, wenn die System-Eigenschaften `java.endorsed.dirs` bzw. `java.ext.dirs` gesetzt sind; jedes Verzeichnis wird mit den enthaltenen Dateien aufgelistet.

Der Abschnitt "Alle System-Eigenschaften:" listet jede System-Eigenschaft mit **Name** und **Wert** in einer Tabelle, die sortiert und gefiltert werden kann.
