**What this page does**

This page lists all long running jobs of the application - the ones currently running as well as the stored results of the finished ones - one row per job, initially sorted by **Start time** with the most recent first.
Click the description of a job to see its details, including its result.
Results of finished jobs can be deleted, one at a time or all at once.

**What happens in the background**

1. Long running jobs are tasks the application executes in the background; when a job finishes, its data and result are stored and stay listed here until they are deleted.
2. For a running job the duration so far is shown, and **End time** and **Success?** stay empty.
3. Depending on the job, the result is a text, a link, a file, or XML or JSON data. XML and JSON are shown as source text. For a file, the absolute path and the file size are shown, or the warning "The file does not (or no longer) exist." if the file is gone.
4. Deleting a result removes only the stored job data. A result file on disk is not deleted.
5. A running job has no result yet and therefore cannot be deleted.

**Options**

* **Refresh** - reloads the list.
* **Delete all** - deletes all stored results of finished jobs at once, without a further confirmation; running jobs are not affected. The button is disabled if there are no stored results.
* **Delete** - shown in the details of a finished job; asks "Should the result of job '...' really be deleted?" and deletes the result after confirming with **Yes**.
* **Description** - the description of the job; the link opens its details.
* **Job type** - the technical type of the job.
* **State** - "Running" or "Finished".
* **Start time** / **End time** - when the job started and finished.
* **Duration** - how long the job ran, in ISO 8601 notation (e.g. PT1M30S for 1 minute and 30 seconds); in the details of a running job it is called **Duration so far**.
* **User** - the user who started the job.
* **Success?** - whether the job finished successfully.
* **Result type** and **Result** - shown in the details of a finished job that has a result.
