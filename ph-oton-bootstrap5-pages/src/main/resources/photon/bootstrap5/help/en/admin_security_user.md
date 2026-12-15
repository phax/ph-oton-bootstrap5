**What this page does**

This page manages the users who can log in to this application.
The users are shown in three tabs: **Active users** (enabled and not deleted), **Disabled users** (not deleted, but not enabled) and **Deleted users**.
Each row shows the **Name**, the **Email**, the **User groups** and the date of the **Last login**; a **User name** column is only shown if the application uses a user name separate from the email address.
**Create new user** opens the form for a new user.
The actions per row are edit, copy, reset password (key icon), delete and undelete, as far as they are possible for that user.
Clicking a name shows the details of the user, including creation and modification dates, the login count, the number of failed logins, the password hash algorithm, the user groups, the roles, custom attributes and the stored user settings.

**What happens in the background**

1. A user gets the roles of all user groups the user belongs to; the details view lists these roles.
2. Deleting a user only marks the user as deleted: the user stays in the **Deleted users** tab and can be restored with undelete.
3. Deleted users cannot be edited and their password cannot be reset.
4. The built-in administrator user cannot be deleted; when editing it, **Enabled?** and the user groups are shown but cannot be changed.
5. While a user is being edited, deleted, undeleted or has its password reset, the user is locked, so that no other administrator can change it at the same time.
6. If the email address is used as the user name, changing the email address also changes the name used to log in.

**Options**

* **User name** - the name used to log in; only shown if the application uses a user name separate from the email address. Mandatory, limited in length and must not be used by another user.
* **First name** - optional.
* **Last name** - mandatory by default.
* **Email address** - mandatory by default; must be a valid email address that is not yet used by another user (ignoring upper and lower case) and is limited in length.
* **Password** and **Password (confirmation)** - only shown when creating or copying a user. Both entries must match. If the application defines password rules, they are shown below the field and the password must fulfil them.
* **Enabled?** - only enabled users are listed under **Active users**. New users are enabled by default.
* **Description** - free text, optional.
* **User groups** - at least one user group must be selected.

**Before and after**

* Create the user groups (and assign roles to them) on the user group page before creating users.
* To change the password of an existing user, use the reset password action (key icon) in the list; the edit form does not contain the password.
* Copy creates a new user prefilled with the data of the selected user; a different email address is needed.
