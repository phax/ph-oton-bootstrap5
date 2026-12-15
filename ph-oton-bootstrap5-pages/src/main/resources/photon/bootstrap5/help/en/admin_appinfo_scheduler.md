**What this page does**

This page shows all job schedulers of the application, one tab per scheduler, with their state and all scheduled jobs and their triggers.
It is meant to check whether background jobs run as expected.
The page is read-only - nothing can be started, paused or changed here.
If there is no scheduler at all, the page shows "No actions are scheduled".

**What happens in the background**

1. If a scheduler is not running, a message at the top of its tab says so: "The scheduler is in standby mode - no jobs are executed at all!", "The scheduler was never started - no jobs are executed at all!" or "The scheduler was shut down - no jobs are executed any more!".
2. If all threads of the thread pool are in use, the warning "The thread pool is fully utilized - further jobs have to wait and may misfire!" is shown.
3. Jobs that are registered but have no trigger are listed under **Jobs without a trigger**, because they are never executed.
4. If the scheduler has context entries, they are listed under **Context**.
5. Date times are shown with a badge that tells the distance to now ("in ..." or "... ago"). The badge is green if the date time is on the expected side of now (e.g. the previous fire time in the past, the next fire time in the future) and red if not. The final fire time has a neutral grey badge.
6. All date times of the page are compared to the same point in time - the moment the page was created.

**Options**

* **Refresh** - reloads the page with the current state.
* **Scheduler state** - "Running" (green), "Standby", "Not started" (both yellow) or "Shut down" (red).
* **Running since** - when the scheduler was started.
* **Summary** - the summary the scheduler reports about itself.
* **Currently executing jobs** - the jobs running at this moment, each with its job class, trigger key, fire time, the time it is **Running for**, the scheduled and the next fire time, the refire count, whether it is recovering and its fire instance ID.
* **Thread pool** - how many of the available threads are in use; red if all are in use.
* **Paused trigger groups** - the trigger groups that are paused. Triggers in these groups do not fire until the group is resumed.
* **Registered calendars** - the calendars that can exclude fire times from triggers.
* **Job listeners** - the registered job listeners with their name and class.

Below, all scheduled jobs are listed by trigger, each with the following information:

* **Job** / **Trigger** - the class of the job and of the trigger.
* **Trigger key** - the key (group and name) of the trigger.
* **Trigger state** - NORMAL (green) is the only state in which the trigger fires as configured. ERROR (red) means the trigger is broken and will not fire again. PAUSED and BLOCKED (yellow) mean the trigger is temporarily not firing. COMPLETE and NONE (grey) mean there is nothing more to expect.
* **Calendar** - the calendar used by the trigger, if any.
* **Start time** / **End time** - when the trigger starts and, if set, ends.
* **Previous fire time** / **Next fire time** - when the trigger fired last and will fire next; "none" if there is no such time.
* **May fire again** - whether the trigger will fire again at all; this tells an exhausted trigger apart from a paused or broken one when there is no next fire time.
* **Final fire time** - the last time the trigger will fire; "none" if it repeats indefinitely.
* **Next fire times** - the next five fire times, the easiest way to check that e.g. a cron expression means what it is supposed to mean.
* **Executions** / **Errors** / **Vetoed** - how often the job was executed, failed or was vetoed; shown only once the job was executed at least once. **Vetoed** is shown only if it is not zero.
* **Runtime** - the minimum, average and maximum runtime of the finished executions in milliseconds.
* **Most recent errors** - the latest failures of the job, the most recent first; only the most recent one is shown with its full stack trace.
* **Misfire instructions** - what the trigger does if it missed a fire time.
* **JobData** - the data passed to the job; "none" if there is none.
