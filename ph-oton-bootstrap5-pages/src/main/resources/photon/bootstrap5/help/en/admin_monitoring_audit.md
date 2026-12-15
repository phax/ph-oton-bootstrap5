**What this page does**

This page shows the audit items recorded by the application.
Each audit item records who did what and when, and whether it succeeded.
Above the tabs, "Earliest available data: " shows the date of the oldest audit item.

The page has three tabs:

* **Latest entries** - the most recent 250 audit items.
* **Entries by date** - all audit items of a single day.
* **Search** - a filtered search over the audit items of the last days.

Each table has the columns **Date**, **User**, **Type**, **Success?** and **Action**, sorted by date with the newest first.
Rows of failed actions are highlighted in red.

**Entries by date**

* **Date** - the day to show; it can neither be before the earliest available data nor in the future. Click **Show** to load it.
* **Previous day**, **Next day** and **Today** move to the neighbouring days or back to today.

**Search**

* **Period** - "Today only" or the last 3, 7, 14 or 30 days, including today. The default is the last 7 days.
* **Search text** - searches action, user ID, user name and type, ignoring case.
* **User** - only audit items of this user, or "All".
* **Type** - only audit items of this type (`create`, `modify`, `delete`, `undelete`, `execute`), or "All".
* **Success?** - "All", "Successful only" or "Failed only".

The search only runs after **Search** was clicked.
The result first shows a "Summary per day" with the number of matching entries per day of the period (**Total**, **Successful**, **Failed**); days with failures are highlighted in red, and each date links to the "Entries by date" tab of that day.
Below that the matching entries are listed.

**What happens in the background**

1. Only the content of the active tab is loaded.
2. The "Entries by date" and "Search" tabs need an audit manager that can query by date. If it cannot, the page shows "The audit manager in use does not support querying by date.".
3. In the "Entries by date" and "Search" tabs at most 5,000 entries are listed. If more entries match, only the most recent ones are shown together with a warning.
4. **Refresh** reloads the page and returns to the "Latest entries" tab.
