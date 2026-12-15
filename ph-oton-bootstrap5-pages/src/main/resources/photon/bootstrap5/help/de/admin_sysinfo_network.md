**Was diese Seite macht**

Diese Seite zeigt auf dem Reiter "Netzwerkkarten" die Netzwerkschnittstellen des Anwendungsservers.
Sie dient nur zur Anzeige.

**Was im Hintergrund passiert**

1. Alle Netzwerkschnittstellen werden beim Anzeigen der Seite ermittelt und als Baum angeordnet: Unterschnittstellen stehen eingerückt unter ihrer übergeordneten Schnittstelle.
2. Schnittstellen auf derselben Ebene werden nach ihrem Anzeigenamen sortiert.
3. Kann ein einzelner Wert nicht ermittelt werden, erscheint in dieser Zelle "Fehler!". Können die Schnittstellen gar nicht ermittelt werden, erscheint "Fehler beim Ermitteln der Netzwerkkarten".

**Optionen**

* **ID** - der technische Name der Schnittstelle.
* **Name** - der Anzeigename der Schnittstelle.
* **MAC Adresse** - die Hardware-Adresse in hexadezimaler Form, sofern die Schnittstelle eine hat und darauf zugegriffen werden kann.
* **Up?** - ob die Schnittstelle aktiv ist.
* **Lb?** - ob es sich um eine Loopback-Schnittstelle handelt.
* **P2P?** - ob es sich um eine Punkt-zu-Punkt-Schnittstelle handelt.
* **MC?** - ob die Schnittstelle Multicast unterstützt.
* **MTU** - die maximale Paketgröße (Maximum Transmission Unit), leer, wenn sie nicht ermittelt werden kann.
* **Virt?** - ob es sich um eine virtuelle Schnittstelle (Unterschnittstelle) handelt.
