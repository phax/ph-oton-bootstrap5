**What this page does**

This page lists all sessions that currently exist in the application, one row per session, with **ID**, the number of **Attributes** and the time of the **Last access**.
The most recently used sessions are shown first, and your own session is marked with " [me]".
Click a session ID to see its details.

The details show the **Scope ID** and whether it is **My session?**, **Scope valid?**, **Scope in destruction?** and **Scope destroyed?**, plus the number of **Attributes**.
For web sessions they also show the **Creation date time**, **Last access date time**, **Session age**, **Session timeout**, **Planned expiration date time** and **Is new session?**.
Below that, a table lists all attributes stored in the session with their type and value.

**Options**

* **Refresh** - reloads the list, or in the details the current session.
* **Back to the list** - returns from the details to the list.

**What happens in the background**

1. The planned expiration is the last access plus the session timeout; a session that is not used until then expires.
2. Sessions are only shown; they cannot be edited or ended on this page.
