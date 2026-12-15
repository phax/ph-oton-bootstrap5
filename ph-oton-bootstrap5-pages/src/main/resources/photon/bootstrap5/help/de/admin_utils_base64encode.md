**Was diese Seite macht**

Diese Seite kodiert eine Datei oder einen Text als Base64.
Der Reiter "Datei hochladen" kodiert eine hochgeladene Datei, der Reiter "Text zum Kodieren eingeben" kodiert direkt eingegebenen Text.

**Was im Hintergrund passiert**

1. Eingegebener Text wird vor dem Kodieren mit UTF-8 in Bytes umgewandelt.
2. Beginnt die Eingabe mit einer Byte-Order-Mark (BOM), nennt eine Warnung die gefundene BOM. Die BOM wird wie alle anderen Bytes mitkodiert.
3. Die Base64-Ausgabe wird in Zeilen von höchstens 76 Zeichen umgebrochen.
4. Eine Meldung zeigt, wie viele Bytes in wie viele Zeichen kodiert wurden.
5. Wird das Ergebnis als Text angezeigt, erscheint es in einem schreibgeschützten Textfeld.
6. Andernfalls erscheint der Link "Kodierte Ergebnisdatei herunterladen". Die Datei heißt `base64-encoded-file.txt`. Das Ergebnis bleibt in Ihrer Sitzung gespeichert, bis Sie den nächsten Inhalt kodieren.

**Optionen**

* **Zu kodierende Datei** - die zu kodierende Datei (Reiter "Datei hochladen"). Pflichtfeld auf diesem Reiter.
* **Zu kodierender Text** - der zu kodierende Text (Reiter "Text zum Kodieren eingeben"). Pflichtfeld auf diesem Reiter.
* **Ergebnis als String anzeigen?** - das Ergebnis als Text anzeigen, statt es zum Herunterladen anzubieten. Standardmäßig angehakt.
* **Base64-kodierte Version erstellen** - führt die Kodierung aus.
