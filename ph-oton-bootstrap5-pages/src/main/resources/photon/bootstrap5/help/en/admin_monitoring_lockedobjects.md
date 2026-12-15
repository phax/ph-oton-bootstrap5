**What this page does**

This page lists all objects that are currently locked, one row per object, with the **Date** the lock was set, the **User** holding the lock and the **ID** of the object.
The newest locks are shown first.
The page is read-only; **Refresh** reloads the list.

**What happens in the background**

1. Pages that support object locking lock an object while a user edits, deletes or runs another action on it, so that no other user can work on the same object at the same time.
2. Another user who opens a locked object gets an error message naming the user who holds the lock.
3. A user's locks are released when that user continues on such a page without working on an object, starts working on another object, or logs out.
