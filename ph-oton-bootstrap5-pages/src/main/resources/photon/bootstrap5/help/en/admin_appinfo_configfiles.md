**What this page does**

This page shows the content of all configuration files that the application has registered for display, one tab per file.
The tab label is the path of the configuration file.
The page is read-only - the files cannot be edited here.

**What happens in the background**

1. On every page view each registered file is read again from its location, so the page always shows the current content.
2. If the application provided a description for a file, it is shown as a heading above the content.
3. The content is shown with syntax highlighting and line numbers, and can be copied to the clipboard.
4. The content is shown exactly as it is stored, including any passwords or other secrets it contains.
5. If a registered file does not exist, its tab label ends with "(!)" and the tab shows the error "The configuration file does not exist!".
6. If no configuration files are registered at all, the page shows "No configuration files are registered.".

**Options**

* **Refresh** - reloads the page and reads all files again.
