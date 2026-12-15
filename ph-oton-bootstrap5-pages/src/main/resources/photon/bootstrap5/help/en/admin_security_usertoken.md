**What this page does**

This page manages user tokens: each user token belongs to one user and holds the access tokens of that user.
The user tokens are shown in two tabs, **Active** and **Deleted**, one row per token with the **User** and whether the token is **Usable?** right now.
**Create new user token** opens the form for a new token.
The actions per row are edit, copy, delete, create a new access token (refresh icon) and revoke the access token (cancel icon), as far as they are possible.
Clicking a user shows the details of the token with the user, the history of all **Access tokens** (newest first, each with its status, its value and its validity) and custom attributes.

**What happens in the background**

1. A user token is usable if it is not deleted and has an active access token that is valid now.
2. Creating a new access token for a token that still has an active one revokes the old access token first; a reason must be given for this. The old access token stays visible in the history, marked as revoked with user, date and reason.
3. Revoking an access token without creating a new one also requires a reason; afterwards the token is no longer usable until a new access token is created.
4. A new access token is valid from the moment it is created, without an end date.
5. If no access token value is entered, a new random value is created.
6. Deleting a user token only marks it as deleted and moves it to the **Deleted** tab; deleted tokens cannot be edited and get no new access tokens.
7. While a user token is being edited, deleted or one of its access tokens is created or revoked, the token is locked, so that no other administrator can change it at the same time.

**Options**

* **User** - the user the token belongs to; only enabled and not deleted users can be selected. Mandatory, and cannot be changed when editing.
* **Access token** - an existing access token from another system (at least 16 characters) can be entered here. If the field stays empty, a new random access token is created. A value that is already in use is rejected. Cannot be changed when editing.
* **Reason** - when revoking an access token: why it is revoked. Mandatory.

**Before and after**

* At least one active user must exist; otherwise the page only shows an error and a **Create new user** button.
* When copying a user token, change or clear the access token, because a value that is already in use is rejected.
