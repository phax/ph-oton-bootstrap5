**What this page does**

This page manages named SMTP settings, i.e. the mail servers the application can use to send emails.
Each row shows the **Name**, the **Host name** (with the port, if one is set) and the **User name**.
**Create new SMTP settings** opens the form for new settings; the actions per row are edit, delete and send a test email.
If the application has the failed emails page, a button leads there.
Clicking a name shows the details of the settings; a stored password is only shown as `***`.
When editing, the password field is always empty; leave it empty to keep the stored password.

**What happens in the background**

1. The default SMTP settings (ID `default`) cannot be deleted.
2. A test email is not sent directly: it is handed over to the mail queue of the application, and the page reports "The test email message was scheduled for sending."
3. While SMTP settings are being edited, deleted or used for a test email, they are locked, so that no other administrator can change them at the same time.

**Options**

* **Name** - a name for these settings. Mandatory.
* **Host name** - name or IP address of the SMTP server. Mandatory.
* **Port** - the port of the SMTP server. Mandatory; must be a valid port number.
* **User name** and **Password** - the credentials for the SMTP server, if it requires them.
* **Character set** - the character set used for the emails. Mandatory.
* **Use SSL?** and **Use STARTTLS?** - whether the connection is secured with SSL or STARTTLS. For new settings, the global email defaults are preselected.
* **Connection timeout (ms)** and **Socket timeout (ms)** - timeouts in milliseconds, 0 or greater. For new settings, the global email defaults are prefilled.
* **Debug SMTP** - enable debugging of the SMTP communication.

For a test email:

* **Sender** and **Receiver** - valid email addresses. Mandatory.
* **Subject** and **Body** - the content of the test email; prefilled with a default text. Mandatory.

**Before and after**

* Use the test email to check new or changed settings.
* If a test email does not arrive, check the failed emails page.
* The global email defaults are shown on the global settings page.
