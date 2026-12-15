**What this page does**

This page shows how the CSS and JS resources of the pages are delivered and lists all resource bundles created so far.
A resource bundle combines several CSS or JS files into a single file, so that a page needs fewer requests.
It also lets you switch the resource cache and the merging of CSS and JS on and off at runtime.

**What happens in the background**

1. **ResourceBundleServlet registered** shows whether the servlet that delivers the resource bundles is registered in the web application. Only if it is, the buttons to change the settings are shown.
2. When CSS or JS merging is enabled, the external CSS or JS files of each page are combined into resource bundles, which then appear in the table below.
3. **Cache enabled** refers to a global cache of the CSS and JS resources, which avoids calculating their hash values again and again.
4. The changes made with the buttons are kept in memory only. After a restart of the application the default values apply again: merging is enabled in production mode, the cache is enabled unless the application runs in debug mode.
5. In debug mode an additional table **Resource bundle directory listing** lists all files in the resource bundle directory; **Active?** shows whether a file belongs to a bundle known to the application.

**Options**

* **Refresh** - reloads the page with the current state.
* **Enable** / **Disable** - toggles the respective setting; a success message confirms the new state, e.g. "Cache is now enabled" or "CSS merging is now disabled".
* **ID** - the ID of the resource bundle.
* **Date** - when the resource bundle was created.
* **Resources** - the paths of all files contained in the resource bundle.
* **Cond comment** - the conditional comment the bundle is wrapped in, if any.
* **CSS media** - the CSS media the bundle applies to, if any.
