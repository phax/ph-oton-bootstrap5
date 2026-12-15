**What this page does**

This page shows a snapshot of all threads of the Java Virtual Machine with their current stack traces.
It is read-only; reload the page to take a new snapshot.

**What happens in the background**

1. All threads and their stack traces are captured when the page is displayed.
2. The heading shows the total number of threads, the minimum, normal and maximum thread priority, and the date and time of the snapshot.
3. The table is fully sorted and filtered in the browser, so that the page stays usable when the server is very busy.

**Options**

* **ID** - the thread ID. The table is initially sorted by this column.
* **Group** - the thread group, including all parent groups, separated by `/`.
* **Name** - the thread name.
* **Prio** - the thread priority.
* **State** - the thread state, for example `RUNNABLE`, `WAITING` or `BLOCKED`.
* **Stacktrace** - the current stack trace of the thread. This column cannot be sorted.
