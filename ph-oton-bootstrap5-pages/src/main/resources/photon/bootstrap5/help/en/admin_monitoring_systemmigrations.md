**What this page does**

This page lists the results of all system migrations, one row per execution, with the **ID** of the migration, the **Date** it was executed, **Success?** and, for failed executions, the **Error message**.
The newest executions are shown first.
The page is read-only; **Refresh** reloads the list.

**What happens in the background**

1. A system migration is a one-off step that the application runs, identified by its ID.
2. The application only runs a migration if it was not yet executed successfully. A failed migration is therefore tried again the next time the application runs it, and then appears several times in the list.
3. The error message of a failed migration is also written to the log.
