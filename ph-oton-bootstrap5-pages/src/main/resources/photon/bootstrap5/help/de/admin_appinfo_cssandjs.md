**Was diese Seite macht**

Diese Seite zeigt alle CSS- und JS-Ressourcen der Anwendung in der Reihenfolge, in der sie in eine Seite eingebunden werden.
Die Seite zeigt nur Informationen an und erlaubt keine Änderungen.

**Was im Hintergrund passiert**

1. Die Tabelle **Global registrierte Ressourcen** listet die Ressourcen auf, die für alle Seiten registriert sind - zuerst die CSS-Dateien, danach die JS-Dateien, so wie sie eingebunden werden. Gibt es keine, zeigt die Seite "Keine Ressourcen registriert".
2. Die Tabelle **In dieser Seite enthaltene Ressourcen (inklusive der globalen und der Ressourcen dieser Anfrage)** wird im Browser aus den Stylesheet- und Script-Elementen befüllt, die tatsächlich in der angezeigten Seite enthalten sind, und enthält daher auch die Ressourcen, die nur bestimmte Seiten registrieren. Sie bleibt leer, wenn JavaScript deaktiviert ist.
3. Ob die Pfade auf die reguläre oder die minimierte Variante einer Datei zeigen, hängt von der aktuellen Einstellung der Anwendung ab.

**Optionen**

* **#** - die Position in der Reihenfolge der Einbindung.
* **Typ** - "CSS" oder "JS".
* **Pfad** - die URL der Ressource; ein Klick darauf öffnet die Datei in einem neuen Browser-Tab.
