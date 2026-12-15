**What this page does**

This page manages the user groups, which connect users with roles.
The user groups are shown in two tabs: **Active user groups** and **Deleted user groups**.
Each row shows the **Name** and whether the group is **In use?**, which means that at least one user is assigned to it.
**Create new user group** opens the form for a new user group; the actions per row are edit, delete and undelete, as far as they are possible.
Clicking a name shows the details of the user group with its description, its users, its roles and custom attributes.

**What happens in the background**

1. Every user assigned to a user group gets all roles of that group; roles of deleted user groups are not granted.
2. Deleting a user group only marks it as deleted: it moves to the **Deleted user groups** tab and can be restored with undelete.
3. A user group can only be deleted if no user is assigned to it; the built-in administrators user group can never be deleted.
4. While a user group is being edited, deleted or undeleted, it is locked, so that no other administrator can change it at the same time.

**Options**

* **Name** - mandatory.
* **Description** - free text, optional.
* **Roles** - at least one role must be selected.

**Before and after**

* Users are assigned to user groups on the user page, not here.
* To delete a user group, first remove all users from it on the user page.
