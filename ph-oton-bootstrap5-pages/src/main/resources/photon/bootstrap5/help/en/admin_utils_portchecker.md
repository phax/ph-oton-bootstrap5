**What this page does**

This page checks whether TCP ports on a remote host can be reached from the application server.
Only TCP ports can be checked.

**What happens in the background**

1. For each port a TCP connection to the host is opened from the server, with a timeout of 3 seconds, and closed again. No data is sent.
2. Proxy servers are not used for the check.
3. Entries in the port field that are not positive numbers are ignored.
4. The result is shown under "Port check results", one line per port, as "Status for" `host:port` followed by the status.

**Options**

* **Hostname** - the hostname or IP address to check. Mandatory.
* **Port(s)** - one or more port numbers, separated by spaces. At least one is mandatory.
* **Check ports** - performs the check.

The status is one of:

* `PORT_IS_OPEN` (green) - the connection was established.
* `PORT_IS_CLOSED` - the host refused the connection.
* `HOST_NOT_EXISTING` - the hostname could not be resolved.
* `CONNECTION_TIMEOUT` - no connection within 3 seconds.
* `GENERIC_IO_ERROR` - any other network error.
