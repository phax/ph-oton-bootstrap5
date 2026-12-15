**Was diese Seite macht**

Diese Seite zeigt die Audit-Einträge, die von der Anwendung aufgezeichnet wurden.
Jeder Audit-Eintrag hält fest, wer wann was gemacht hat und ob es erfolgreich war.
Über den Reitern zeigt "Älteste verfügbare Daten: " das Datum des ältesten Audit-Eintrags.

Die Seite hat drei Reiter:

* **Neueste Einträge** - die neuesten 250 Audit-Einträge.
* **Einträge nach Datum** - alle Audit-Einträge eines einzelnen Tages.
* **Suche** - eine gefilterte Suche über die Audit-Einträge der letzten Tage.

Jede Tabelle hat die Spalten **Datum**, **Benutzer**, **Typ**, **Erfolg?** und **Aktion** und ist nach Datum sortiert, die neuesten zuerst.
Zeilen fehlgeschlagener Aktionen sind rot hervorgehoben.

**Einträge nach Datum**

* **Datum** - der anzuzeigende Tag; er darf weder vor den ältesten verfügbaren Daten noch in der Zukunft liegen. Mit **Anzeigen** wird er geladen.
* **Vorheriger Tag**, **Nächster Tag** und **Heute** wechseln zu den benachbarten Tagen oder zurück zum heutigen Tag.

**Suche**

* **Zeitraum** - "Nur heute" oder die letzten 3, 7, 14 oder 30 Tage, jeweils einschließlich heute. Vorgabe sind die letzten 7 Tage.
* **Suchtext** - durchsucht Aktion, Benutzer-ID, Benutzername und Typ ohne Berücksichtigung der Groß-/Kleinschreibung.
* **Benutzer** - nur Audit-Einträge dieses Benutzers, oder "Alle".
* **Typ** - nur Audit-Einträge dieses Typs (`create`, `modify`, `delete`, `undelete`, `execute`), oder "Alle".
* **Erfolg?** - "Alle", "Nur erfolgreiche" oder "Nur fehlgeschlagene".

Die Suche wird erst ausgeführt, nachdem auf **Suchen** geklickt wurde.
Das Ergebnis zeigt zuerst eine "Zusammenfassung pro Tag" mit der Anzahl der passenden Einträge je Tag des Zeitraums (**Gesamt**, **Erfolgreich**, **Fehlgeschlagen**); Tage mit Fehlern sind rot hervorgehoben, und jedes Datum verweist auf den Reiter "Einträge nach Datum" für diesen Tag.
Darunter werden die passenden Einträge aufgelistet.

**Was im Hintergrund passiert**

1. Es wird nur der Inhalt des aktiven Reiters geladen.
2. Die Reiter "Einträge nach Datum" und "Suche" benötigen einen Audit-Manager, der nach Datum abfragen kann. Ist das nicht der Fall, zeigt die Seite "Der verwendete Audit-Manager unterstützt keine Abfrage nach Datum.".
3. In den Reitern "Einträge nach Datum" und "Suche" werden höchstens 5.000 Einträge aufgelistet. Passen mehr Einträge, werden nur die neuesten zusammen mit einer Warnung angezeigt.
4. **Aktualisieren** lädt die Seite neu und kehrt zum Reiter "Neueste Einträge" zurück.
