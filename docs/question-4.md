# Question 4 - Scatter and Gather
Run scripts/run-scatter-gather.bat multicore (or niodev, native, hybdev). Four ranks receive four integers each from 1..16, double them and gather the result at rank zero. Expected final array: [2, 4, 6, 8, 10, 12, 14, 16, 18, 20, 22, 24, 26, 28, 30, 32]. Two or eight ranks must print the process-count error.
