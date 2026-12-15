**What this page does**

This page shows all CSS and JS resources of the application in the order in which they are included in a page.
The page is read-only.

**What happens in the background**

1. The table **Globally registered resources** lists the resources that are registered for all pages - the CSS files first, then the JS files, as they are included. If there are none, the page shows "No resources registered".
2. The table **Resources included in this page (including the global and the per-request resources)** is filled in the browser from the stylesheet and script elements actually contained in the displayed page, so it also contains the resources that only specific pages register. It stays empty if JavaScript is disabled.
3. Whether the paths point to the regular or the minified variant of a file depends on the current setting of the application.

**Options**

* **#** - the position in the order of inclusion.
* **Type** - "CSS" or "JS".
* **Path** - the URL of the resource; clicking it opens the file in a new browser tab.
