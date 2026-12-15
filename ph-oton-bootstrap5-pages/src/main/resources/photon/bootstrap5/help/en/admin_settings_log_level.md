**What this page does**

This page changes the root log level of the underlying Log4J 2.x logging while the application is running.
It shows the **Existing log level** and lets you choose a **New log level**; **Change log level** applies it.
If Log4J 2.x is not available, the page only shows the warning "Log4J2 is not in the classpath".

**What happens in the background**

1. The new level is set as the root log level and overwrites any custom log levels.
2. The setting is only active during the current application session; after a restart the logging configuration applies again.
3. The change is logged before and after it is made, and an audit entry with the old and the new level is written.
4. If the selected level is the same as the existing one, nothing is changed and a message says so.

**Options**

* **New log level** - one of OFF, FATAL, ERROR, WARN, INFO, DEBUG, TRACE or ALL, each shown with its numeric value. Mandatory. From OFF (nothing is logged) to ALL (everything is logged), each level logs more than the previous one.
