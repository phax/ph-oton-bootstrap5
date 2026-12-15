**What this page does**

This page lists all operating system environment variables of the application server process, one row per variable, in a table that can be sorted and filtered.
It is read-only.

**What happens in the background**

1. The environment variables are read when the page is displayed.
2. The value of every variable whose name starts with `secret_` (in any upper or lower case) is not shown; "*hidden*" is displayed instead.

**Options**

* **Name** - the name of the environment variable. The table is initially sorted by this column.
* **Value** - the value of the environment variable.
