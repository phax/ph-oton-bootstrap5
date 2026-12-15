**What this page does**

This page lists all users who are currently logged in, one row per login, with **User name**, **Login time** and **Last access**.
The most recent logins are shown first.
Click the user name to see the **Details of logged in user**: **User ID**, **User name**, **Login time**, **Last access**, the **Logout time** if there is one, and the **Session ID**.
If custom attributes are stored with the login, they are listed under **Attributes** with their **Name** and **Value**.

**Options**

* The key icon in the **Actions** column ("Log out user ...") logs out the user after a confirmation question.
* **Refresh** - reloads the list.

**What happens in the background**

1. Logging out a user destroys that user's session, which ends the login. The user has to log in again.
2. The logout is not offered for administrators, for disabled or deleted users, and for your own login.
3. If the user was no longer logged in, an error message is shown instead of the success message.
4. Login entries cannot be edited.
