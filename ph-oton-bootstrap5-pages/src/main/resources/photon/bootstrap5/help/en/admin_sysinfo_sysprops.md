**What this page does**

This page shows selected runtime information about the application server and all Java system properties.
It is read-only.

**What happens in the background**

1. All values are determined when the page is displayed.
2. In the list of all system properties, a value of a property whose name ends in `.path` or `.dirs` is split at the path separator and shown one entry per line.

**Options**

The section "Special system properties:" contains:

* **Operating system**, **Number of processors**, **System charset** and **System locale**.
* **Free memory**, **Max memory** and **Total memory** - the memory of the Java Virtual Machine, in bytes and in a readable unit.
* **Context classloader** and **System classloader**.
* **Data directory** - the directory in which the application stores its data, with its total, free and usable space.
* **WebApp directory** - the directory of the web application, with its total, free and usable space. If it does not exist, "Not a directory" and the path are shown.
* **Application startup time** and **Uptime** - the uptime is shown as an ISO 8601 duration (for example `PT2H30M`).
* **JCE Unlimited Strength Policy** - whether unlimited strength cryptography is available.
* **Endorsed directory** and **Extension directory** - only shown if the system properties `java.endorsed.dirs` or `java.ext.dirs` are set; each directory is listed with the files it contains.

The section "All system properties:" lists every system property with **Name** and **Value** in a table that can be sorted and filtered.
