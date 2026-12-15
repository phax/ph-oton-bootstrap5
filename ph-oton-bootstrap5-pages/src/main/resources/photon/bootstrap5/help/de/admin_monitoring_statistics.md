**Was diese Seite macht**

Diese Seite zeigt die Laufzeitstatistiken, die die Anwendung und die von ihr verwendeten Bibliotheken sammeln, aufgeteilt auf vier Reiter:

* **Zeiten** - wie lange Vorgänge gedauert haben: **Aufrufe**, **Minimum (ms)**, **Maximum (ms)**, **Durchschnitt (ms)** und **Summe (ms)**. Sortiert nach der Summe, die höchste zuerst.
* **Größe** - Größen verarbeiteter Daten: **Aufrufe**, **Minimum**, **Maximum**, **Durchschnitt** und **Summe**.
* **Zähler** - wie oft etwas passiert ist: **Aufrufe** und **Anzahl**.
* **Cache** - wie gut Caches funktionieren: **Aufrufe**, **Cache hit**, **Cache hit %**, **Cache miss** und **Cache miss %**. Sortiert nach den Fehlzugriffen, die meisten zuerst.

Jede Zeile ist durch ihren **Name** gekennzeichnet; Statistiken, die pro Schlüssel geführt werden, zeigen den Schlüssel in der Spalte **Schlüssel**.
Es werden nur Statistiken angezeigt, die mindestens einmal verwendet wurden.

**Optionen**

* **Aktualisieren** - lädt die aktuellen Werte neu.
* **Herunterladen** - lädt alle Statistiken als XML-Datei herunter.

**Was im Hintergrund passiert**

1. Die Statistiken werden nur im Speicher gehalten und beginnen daher bei jedem Neustart der Anwendung wieder bei null.
2. Die Seite zeigt die Werte nur an; hier kann nichts geändert oder zurückgesetzt werden.
