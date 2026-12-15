**What this page does**

This page sends an HTTP or HTTPS request from the application server to any URI and shows the response.
It helps to find network connectivity problems, such as blocked firewalls, proxy settings or TLS issues, as seen from the server and not from your browser.

**What happens in the background**

1. The request is sent with the HTTP client settings of the selected configuration. No request body and no additional request headers are sent.
2. The query and its outcome are written to the server log.
3. The page shows the URI, the configuration used and a "success" or "error" badge, followed by the time the query took in milliseconds.
4. If the server answers with a status code below 300 and a response body, the response protocol version, status code, reason phrase, the charset used, a table of all response HTTP headers and the response body are shown. The charset is taken from the `Content-Type` of the response, UTF-8 otherwise.
5. If the server answers with a status code of 300 or higher, or the connection fails, the result is "error" and the text field shows the technical details of the failure instead of the response body.

**Options**

* **Configuration to use** - the HTTP client configuration. "System default settings" is always available; the application may register further configurations. Mandatory.
* **HTTP method** - the HTTP method to use. All common methods except `CONNECT` are offered. Default is `GET`. Mandatory.
* **URI to query** - the full URI to request. It must start with `http://` or `https://`. Mandatory.
* **Query now** - sends the request.
