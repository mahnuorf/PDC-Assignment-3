# Question 3 - Ping-Pong
Run scripts/run-pingpong.bat multicore (or niodev, native, hybdev). Exactly two ranks exchange a counter using Send and Recv, tags 100 and 101. Rank 1 increments the counter and returns it. Both finish at 10. One or four ranks must print the process-count error. See automated tests for exact message assertions.
