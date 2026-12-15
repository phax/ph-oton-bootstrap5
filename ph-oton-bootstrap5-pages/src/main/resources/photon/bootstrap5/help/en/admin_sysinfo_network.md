**What this page does**

This page shows the network interfaces of the application server on the tab "Network interfaces".
It is read-only.

**What happens in the background**

1. All network interfaces are determined when the page is displayed and arranged as a tree: sub-interfaces are listed below their parent interface and indented.
2. Interfaces on the same level are sorted by their display name.
3. If a single value cannot be determined, "Error!" is shown in that cell. If the interfaces cannot be determined at all, "Error determining network interfaces" is shown.

**Options**

* **id** - the technical name of the interface.
* **Name** - the display name of the interface.
* **MAC address** - the hardware address in hexadecimal, if the interface has one and it can be accessed.
* **Up?** - whether the interface is up and running.
* **Lb?** - whether it is a loopback interface.
* **P2P?** - whether it is a point-to-point interface.
* **MC?** - whether the interface supports multicasting.
* **MTU** - the maximum transmission unit, empty if it cannot be determined.
* **Virt?** - whether it is a virtual interface (sub-interface).
