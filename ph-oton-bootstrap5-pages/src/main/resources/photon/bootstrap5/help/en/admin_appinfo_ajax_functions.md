**What this page does**

This page lists all AJAX functions registered in the application, one row per function, initially sorted by **ID**.
Below, the table **Callbacks** lists all globally registered AJAX callbacks that are invoked around the execution of the AJAX functions.
The page is read-only.

**Options**

* **ID** - the name under which the AJAX function is registered.
* **Factory** - the technical representation of the factory that creates the executor for each invocation.
* **Target URL** - the URL under which the AJAX function can be invoked.
* **Type** - the kind of callback: `Exception` (invoked when an AJAX function fails), `BeforeExecution` and `AfterExecution` (invoked before and after each execution) or `LongRunningExecution` (invoked when an execution takes longer than the configured limit).
* **Callback** - the technical representation of the callback.
