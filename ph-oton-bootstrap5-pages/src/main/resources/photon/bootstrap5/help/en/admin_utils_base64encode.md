**What this page does**

This page encodes a file or a text as Base64.
The tab "Upload file" encodes an uploaded file, the tab "Edit text to encode" encodes text entered directly.

**What happens in the background**

1. Entered text is converted to bytes using UTF-8 before it is encoded.
2. If the input starts with a byte order mark (BOM), a warning names the BOM found. The BOM is encoded like all other bytes.
3. The Base64 output is broken into lines of at most 76 characters.
4. A message shows how many bytes were encoded into how many characters.
5. If the result is shown as text, it is displayed in a read-only text field.
6. Otherwise the link "Download encoded result file" is shown. The file is named `base64-encoded-file.txt`. The result is kept in your session until you encode the next content.

**Options**

* **File to encode** - the file to encode (tab "Upload file"). Mandatory on this tab.
* **Text to encode** - the text to encode (tab "Edit text to encode"). Mandatory on this tab.
* **Show result as String?** - show the result as text instead of offering it for download. Ticked by default.
* **Create Base64 encoded version** - performs the encoding.
