**What this page does**

This page shows global settings of the running application in two tabs.
The tab **Global settings** lets you switch **Debug mode** and **Production mode** on or off; **Save** applies the change.
The tab **Email default settings** is read-only and shows the global defaults for sending emails: **Email queue length**, **Maximum send count**, **SSL**, **STARTTLS**, **Connection timeout** and **Socket timeout** (both in milliseconds) and the registered **ConnectionListener** and **EmailDataTransportListener** objects (**none** if there are none).

**What happens in the background**

1. The changes take effect immediately in the running application.
2. They are only held in memory and are not stored by this page; after a restart the application's own configuration applies again.
3. Enabling **Production mode** always disables **Debug mode**, even if both checkboxes are ticked.

**Options**

* **Debug mode** - switches the debug mode of the application on or off.
* **Production mode** - switches the production mode of the application on or off.
