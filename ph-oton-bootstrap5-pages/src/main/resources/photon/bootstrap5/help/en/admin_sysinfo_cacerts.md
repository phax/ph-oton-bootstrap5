**What this page does**

This page shows the trusted certificates of the Java trust store files that the application server can find.
It is read-only.

**What happens in the background**

1. Up to three file locations are checked, in this order: the file named in the system property `javax.net.ssl.trustStore` (only if it is set), `<java.home>/lib/security/cacerts` and `<java.home>/jre/lib/security/cacerts`.
2. Each location is listed as "Checking file" followed by the absolute path.
3. If the file does not exist, "File does not exist" is shown; if it exists but cannot be read, "File exists but cannot be read" is shown.
4. Otherwise the file is loaded as a JKS key store with the default password `changeit`. If loading fails, "Failed to load the keystore" and the reason are shown.
5. For a loaded file, every entry is shown as one row of a table that can be sorted and filtered.

**Options**

* **Alias** - the name of the entry in the trust store.
* **Subject** - the subject of the certificate. The table is initially sorted by this column.
* **Root cert?** - whether subject and issuer are identical. For other certificates the issuer is shown next to the answer.
* **Valid from** / **Valid to** - the validity period of the certificate.

Entries that are not trusted certificates, or that are not X.509 certificates, are marked as such instead of showing the details.
