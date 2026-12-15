**What this page does**

This page decodes Base64 encoded text, either into a downloadable file or into readable text.

**What happens in the background**

1. Line breaks and other whitespace in the input are ignored.
2. If the input is not valid Base64, the error "The provided String to decode is not Base64 encoded!" is shown.
3. On success a message shows how many characters were decoded into how many bytes.
4. If the result is shown as text, the bytes are converted with the selected charset and displayed in a read-only text field.
5. Otherwise the link "Download decoded result file" is shown. The file is named `base64-decoded-file.dat`; its MIME type is determined from the content, falling back to `application/octet-stream`. The result is kept in your session until you decode the next content.

**Options**

* **Content to decode** - the Base64 text to decode. Mandatory.
* **Show result as String?** - show the result as text instead of offering it for download. Not ticked by default.
* **Charset** - the charset used to turn the decoded bytes into text. Only visible and required if "Show result as String?" is ticked. Default is UTF-8.
* **Create Base64 decoded version** - performs the decoding.
