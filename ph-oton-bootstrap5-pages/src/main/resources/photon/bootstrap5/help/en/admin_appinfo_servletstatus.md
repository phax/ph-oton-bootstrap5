**What this page does**

This page lists the status of the servlets of the web application that report their status to the framework, one row per servlet class, initially sorted by **Servlet class**.
The page is read-only.

**Options**

* **Refresh** - reloads the page with the current figures.
* **Servlet class** - the fully qualified class name of the servlet.
* **Status** - the current life cycle status of the servlet: "Constructed" (the servlet object was created), "Initialized" (the servlet was initialised and is ready to serve requests) or "Destroyed" (the servlet was taken out of service).
* **Invocations** - how often the servlet was invoked since the web application was started.
* **Initialized** - when the servlet was initialised; empty if it was never initialised.
