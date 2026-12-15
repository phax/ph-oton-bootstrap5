**What this page does**

This page lists all API endpoints registered in the application, one row per endpoint, initially sorted by **Target URL**.
Below, the table **Callbacks** lists all globally registered API callbacks that are invoked around the execution of the endpoints.
The page is read-only.

**Options**

* **Verb** - the HTTP method of the endpoint (e.g. GET or POST).
* **Target URL** - the path of the endpoint, including any path variables.
* **Factory** - the technical representation of the factory that creates the executor for each invocation.
* **Headers** - the names of the HTTP headers that a request must contain.
* **Parameters** - the names of the request parameters that a request must contain.
* **MIME types** - the MIME types that are allowed for the data sent to the endpoint.
* **Filter?** - whether the endpoint has an execution filter that decides whether an invocation is executed at all.
* **Exception?** - whether the endpoint has its own exception mapper that turns errors into a response.
* **Type** - the kind of callback: `Exception` (invoked when an API invocation fails), `BeforeExecution` and `AfterExecution` (invoked before and after each execution) or `LongRunningExecution` (invoked when an execution takes longer than the configured limit).
* **Callback** - the technical representation of the callback.
