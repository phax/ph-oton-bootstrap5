**Was diese Seite macht**

Diese Seite zeigt und ändert die Einstellungen, die steuern, wie die Anwendung ihre HTML-Seiten erzeugt.
Einige Werte werden nur angezeigt, die Kontrollkästchen können geändert werden und werden mit **Speichern** übernommen.
**ResourceBundle Einstellungen** öffnet die Seite mit den Einstellungen für die Bündelung von JS- und CSS-Ressourcen.

**Was im Hintergrund passiert**

1. Die Änderungen wirken für alle danach erzeugten Seiten.
2. Sie werden nur im Speicher gehalten und von dieser Seite nicht gespeichert; nach einem Neustart gilt wieder die Konfiguration der Anwendung.

**Optionen**

* **HTML-Version** - die für die Ausgabe verwendete HTML-Version (nur Anzeige).
* **HTML formatieren?** - HTML eingerückt und lesbar statt kompakt ausgeben.
* **CSS formatieren?** - CSS lesbar statt optimiert ausgeben.
* **JS formatieren?** - JavaScript eingerückt und ausgerichtet statt kompakt ausgeben.
* **Konsistenzprüfungen aktiv?** - das HTML während der Erzeugung auf Konsistenz prüfen.
* **Out-of-band Knoten extrahieren?** - Out-of-band Knoten (etwa Skripte und Styles) beim Erzeugen aus dem Seiteninhalt herauslösen.
* **Auto-Vervollständigung für Passwort-Felder?** - dem Browser erlauben, Passwort-Felder automatisch auszufüllen.
* **JavaScript document.ready Ersteller**, **`<script>` Modus**, **`<style>` Modus** und **Zeilenumbruch** - Informationen zur aktuellen Konfiguration der Ausgabe (nur Anzeige).
* **Out-of-band Knoten debuggen?** - Details zur Behandlung der Out-of-band Knoten in das Log der Anwendung schreiben.
* **`<script>`-Element in `<body>`?** - Script-Elemente im Body statt im Head platzieren.
* **Nicht-optimierte JS/CSS inkludieren?** - die regulären statt der minimierten JS- und CSS-Dateien einbinden.
* **'nonce'-Attribut von `<script>` setzen?** und **'nonce'-Attribut von `<style>` setzen?** - Script- und Style-Elementen ein 'nonce'-Attribut hinzufügen.
* **Formular Label Suffix für optionale Felder**, **Formular Label Suffix für alternative Felder**, **Formular Label Suffix für Pflichtfelder** und **Formular Label Abschluss** - die Texte, die an Formular-Beschriftungen angehängt werden (nur Anzeige; **keines**, wenn leer).
