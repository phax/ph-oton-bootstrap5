**What this page does**

This page lists all emails that could not be sent, one row per email, and lets you view, resend and delete them.
The list shows **ID**, **Error date**, **SMTP settings**, **Subject** and **Error message**, newest first.
Click the ID to see the details of an email.

The details show the SMTP settings that were used, the original **Sending date**, the **Email type**, the sender and recipients, **Subject**, **Body**, **Attachments** and the **Error message**, together with a table of the per-recipient errors (**Recipient address**, **Address valid**, **Error message**) if any are known.

**Options**

* **Resend all** - puts all failed emails back into the sending queue, each with the SMTP settings it was originally sent with.
* **Resend all (with current SMTP settings)** - the same, but all emails are sent with the current default SMTP settings.
* **Delete all** - removes all failed emails from the list.
* **SMTP Settings** - opens the SMTP settings page, if that page is part of the menu.
* In the details: **Resend**, **Resend (with current SMTP settings)** and **Delete** do the same for the single email. Deleting a single email has to be confirmed.

The "all" buttons are disabled when the list is empty.

**What happens in the background**

1. Resending removes the email from this list and queues it for sending again.
2. "Resend all" and "Delete all" are executed immediately, without a confirmation question.
3. Emails cannot be edited.

**Before and after**

* If the error was caused by wrong SMTP settings, correct them on the SMTP settings page first and then use one of the "(with current SMTP settings)" buttons.
