**What this page does**

This page shows and changes the settings that control how the application renders its HTML pages.
Some values are only shown, the checkboxes can be changed and are applied with **Save**.
**ResourceBundle settings** opens the page with the settings for the bundling of JS and CSS resources.

**What happens in the background**

1. The changes take effect for all pages rendered afterwards.
2. They are only held in memory and are not stored by this page; after a restart the application's own configuration applies again.

**Options**

* **HTML version** - the HTML version used for the output (read-only).
* **Format HTML?** - write the HTML indented and readable instead of compact.
* **Format CSS?** - write CSS readable instead of optimised.
* **Format JS?** - write JavaScript indented and aligned instead of compact.
* **Consistency checks enabled?** - run consistency checks on the HTML while it is created.
* **Extract out-of-band nodes?** - extract out-of-band nodes (such as scripts and styles) from the page content during rendering.
* **Auto complete for password fields?** - allow the browser to auto-fill password fields.
* **JavaScript document.ready provider**, **`<script>` mode**, **`<style>` mode** and **New line** - read-only information about the current rendering configuration.
* **Debug out-of-band nodes?** - write details about the handling of out-of-band nodes to the application log.
* **Put `<script>` elements in `<body>`?** - place script elements in the body instead of the head.
* **Include non-minified JS/CSS?** - include the regular instead of the minified JS and CSS files.
* **Set 'nonce' attribute of `<script>` elements?** and **Set 'nonce' attribute of `<style>` elements?** - add a 'nonce' attribute to script and style elements.
* **Form label suffix for optional fields**, **Form label suffix for alternative fields**, **Form label suffix for mandatory fields** and **Form label end** - the texts appended to form labels (read-only; **none** if empty).
