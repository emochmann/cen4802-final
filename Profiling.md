# Software Profiling

## Profiling Overview

For this project, I used Java Flight Recorder (JFR) to analyze the performance of my To-Do List application while it was running inside a Kubernetes container. I used the jcmd command to identify the Java process and started a 60-second recording. While the recording was running, I generated repeated HTTP requests to create application activity.

## Profiling Results

The recording was successfully created inside the Kubernetes container and copied to my local computer for analysis.

| Metric | Result |
|---|---|
| Recording Duration | 60 seconds |
| Recording File Size | 656 KB |
| Java Execution Samples | 18 |
| Native Method Samples | 2,897 |
| Object Allocation Samples | 651 |
| CPU Load Measurements | 60 |
| Garbage Collection Events | 1 |

## Execution Sample Analysis

The execution samples showed activity involving Hibernate, MySQL, and Tomcat. One method that appeared multiple times was `TodoManager.getTasks()` at line 90. This method was called by `TodoServlet.doGet()` at line 71.

This shows that retrieving tasks from the database was a recurring operation while the application processed requests.

## Object Allocation Analysis

The object allocation samples showed that Hibernate creates objects when retrieving and processing tasks from the database. I also found object allocation activity related to formatting log messages at line 92 of `TodoManager.java`.

These allocations are expected because the application retrieves database records and generates log messages when processing requests.

## Potential Performance Improvements

One potential improvement would be to implement a more efficient database connection pool to help manage database connections as application traffic increases.

Another improvement would be to implement pagination so that the application does not have to retrieve every task from the database at once if the task list becomes large.

The application could also use different logging levels to reduce unnecessary log messages during normal operation while still keeping important warnings and errors.

## Conclusion

Java Flight Recorder allowed me to examine how my application uses resources internally while running in Kubernetes. The profiling results helped me identify areas that could be improved as the application grows. Although the recording did not establish a major performance bottleneck, it provided useful information about database operations, memory allocations, and application logging.

