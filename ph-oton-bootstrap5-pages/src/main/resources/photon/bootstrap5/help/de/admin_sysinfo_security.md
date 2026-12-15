**Was diese Seite macht**

Diese Seite zeigt die Java-Sicherheitskonfiguration des Anwendungsservers: die Sicherheits-Eigenschaften, die installierten Security-Provider, deren Algorithmen und die verfügbaren SSL/TLS-Kontexte.
Sie dient nur zur Anzeige.

**Was im Hintergrund passiert**

1. Die Sicherheits-Eigenschaften werden aus der Datei `<java.home>/lib/security/java.security` gelesen. Setzt diese Datei `security.overridePropertiesFile` auf `true` und nennt die System-Eigenschaft `java.security.properties` eine andere Datei, wird stattdessen der Inhalt dieser anderen Datei angezeigt.
2. Die Provider werden nach Name und Version sortiert.
3. Für jeden SSL-Kontext-Algorithmus wird ein SSL-Kontext mit den Standard-Einstellungen erzeugt, um dessen Protokolle und Cipher Suites auszulesen. Schlägt das fehl, wird die Fehlermeldung in der Zeile angezeigt.

**Optionen**

* **Attribute** - die Sicherheits-Eigenschaften mit **Name** und **Wert**.
* **Provider** - alle installierten Security-Provider mit **Name**, **Version** und **Info**.
* **Algorithmen** - alle Dienste aller Provider mit **Provider**, **Typ**, **Algorithmus** und **Klassenname**.
* Ein Reiter pro Provider (benannt nach Provider und Version) - die Dienste dieses Providers und unter **Eigenschaften** alle Eigenschaften des Providers.
* **SSLContext** - jeder SSL-Kontext jedes Providers mit **Standard Protokolle**, **Standard Cipher Suites**, **Unterstützte Protokolle** und **Unterstützte Cipher Suites**.
