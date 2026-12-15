**Was diese Seite macht**

Diese Seite dekodiert Base64-kodierten Text, entweder in eine herunterladbare Datei oder in lesbaren Text.

**Was im Hintergrund passiert**

1. Zeilenumbrüche und andere Leerzeichen in der Eingabe werden ignoriert.
2. Ist die Eingabe kein gültiges Base64, erscheint der Fehler "Der angegebene String ist nicht Base64-kodiert!".
3. Bei Erfolg zeigt eine Meldung, wie viele Zeichen in wie viele Bytes dekodiert wurden.
4. Wird das Ergebnis als Text angezeigt, werden die Bytes mit dem gewählten Zeichensatz umgewandelt und in einem schreibgeschützten Textfeld angezeigt.
5. Andernfalls erscheint der Link "Dekodierte Ergebnisdatei herunterladen". Die Datei heißt `base64-decoded-file.dat`; ihr MIME-Typ wird aus dem Inhalt ermittelt, ersatzweise `application/octet-stream`. Das Ergebnis bleibt in Ihrer Sitzung gespeichert, bis Sie den nächsten Inhalt dekodieren.

**Optionen**

* **Zu dekodierender Inhalt** - der zu dekodierende Base64-Text. Pflichtfeld.
* **Ergebnis als String anzeigen?** - das Ergebnis als Text anzeigen, statt es zum Herunterladen anzubieten. Standardmäßig nicht angehakt.
* **Zeichensatz** - der Zeichensatz, mit dem die dekodierten Bytes in Text umgewandelt werden. Nur sichtbar und erforderlich, wenn "Ergebnis als String anzeigen?" angehakt ist. Standard ist UTF-8.
* **Base64-dekodierte Version erstellen** - führt die Dekodierung aus.
