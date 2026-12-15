**What this page does**

This page shows the Java security configuration of the application server: the security properties, the installed security providers, their algorithms and the available SSL/TLS contexts.
It is read-only.

**What happens in the background**

1. The security properties are read from the file `<java.home>/lib/security/java.security`. If that file sets `security.overridePropertiesFile` to `true` and the system property `java.security.properties` names another file, the content of that other file is shown instead.
2. The providers are sorted by name and version.
3. For every SSL context algorithm an SSL context is created with the default settings, to read its protocols and cipher suites. If that fails, the error message is shown in the row.

**Options**

* **Attributes** - the security properties with **Name** and **Value**.
* **Providers** - all installed security providers with **Name**, **Version** and **Info**.
* **Algorithms** - all services of all providers with **Provider**, **Type**, **Algorithm** and **Class name**.
* One tab per provider (named after the provider and its version) - the services of this provider and, under **Properties**, all properties of the provider.
* **SSLContext** - every SSL context of every provider with **Default protocols**, **Default cipher suites**, **Supported protocols** and **Supported cipher suites**.
