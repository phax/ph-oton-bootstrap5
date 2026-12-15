**What this page does**

This page lists all roles of the application in the tab **Active roles**, one row per role, with the **Name** and whether the role is **In use?**, which means that it is assigned to at least one user group.
Roles are defined by the application; they cannot be created or edited on this page.
Clicking a name shows the details of the role with its description, the user groups it is assigned to, the users of these user groups and custom attributes.

**What happens in the background**

1. A user has a role if the user belongs to a user group that has this role.
2. A role can only be deleted if it is not assigned to any user group; the built-in administrator role can never be deleted.
3. A deleted role cannot be restored on this page.

**Before and after**

* Roles are assigned to user groups on the user group page.
* To delete a role, first remove it from all user groups.
