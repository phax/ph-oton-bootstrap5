**What this page does**

This page shows the runtime statistics that the application and the libraries it uses collect, grouped into four tabs:

* **Timer** - how long operations took: **Invocations**, **Minimum (ms)**, **Maximum (ms)**, **Average (ms)** and **Sum (ms)**. Sorted by the sum, highest first.
* **Size** - sizes of processed data: **Invocations**, **Minimum**, **Maximum**, **Average** and **Sum**.
* **Counter** - how often something happened: **Invocations** and **Count**.
* **Cache** - how well caches work: **Invocations**, **Cache hit**, **Cache hit %**, **Cache miss** and **Cache miss %**. Sorted by the misses, highest first.

Each row is identified by its **Name**; statistics that are kept per key show the key in the **Key** column.
Only statistics that were used at least once are shown.

**Options**

* **Refresh** - reloads the current values.
* **Download** - downloads all statistics as an XML file.

**What happens in the background**

1. The statistics are held in memory only, so they start from zero whenever the application is restarted.
2. The page only shows the values; nothing can be changed or reset here.
