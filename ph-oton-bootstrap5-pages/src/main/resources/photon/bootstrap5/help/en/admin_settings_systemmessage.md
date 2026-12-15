**What this page does**

This page manages the system message: a single, application-wide message.
It shows when the message was last updated and the current message with its type, or "No system message present.".
**Edit** opens the form to change the message; **Reset system message** removes the current message.

**What happens in the background**

1. Saving stores the new type and message; saving an empty message resets the system message.
2. The **Preview** tab of the message field shows how the message will look, without storing it.
3. Below the message field the page states how the message is rendered - as plain text or with Markdown, depending on the application.

**Options**

* **Severity** - the type of the message: Information, Warning, Error or Success. It determines how the message is displayed.
* **Message** - the text of the message, written in the **Write** tab.
