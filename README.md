# PDC Assignment 3 - Mahnoor Fatima

Java 17 / MPJ Express 0.44 on Windows. Four questions cover debugging, communication devices and runtime options, Ping-Pong, and Scatter/Gather.

## Setup and execution
Install Java 17, MPJ Express 0.44, Eclipse with MPJ plugin, MS-MPI runtime and SDK, and Visual Studio C++ workload. Set JAVA_HOME, MPJ_HOME and PATH. In Eclipse set the classpath variable MPJ_HOME to the MPJ installation directory. Import workspace/PDC_Assignment3 as an existing project.

From the repository root run `scripts\compile-java.bat`, then `scripts\run-mpj.bat 4 multicore HelloMPJ`. Start the MPJ daemon with `mpjdaemon.bat -boot` before NIO or hybrid runs. Native execution requires the DLL build and deployment described below.

- [Question 1](docs/question-1.md)
- [Question 2](docs/question-2.md)
- [Question 3](docs/question-3.md)
- [Question 4](docs/question-4.md)
- [Native source and deployment](docs/native-source-provenance.md)
- [Cross-device testing](docs/cross-device-testing.md)

Run `powershell -NoProfile -ExecutionPolicy Bypass -File tests/run-all.ps1` for multicore regression tests. Run `tests/run-cross-device.ps1` with each device as described in the testing guide. Generated binaries, local third-party source and logs are intentionally excluded. Screenshots are maintained in the separate assignment report.

- [Verified regression results](tests/verified-results.md)
