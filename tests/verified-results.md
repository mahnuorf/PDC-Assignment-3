# Verified regression results

Tested revision: 084deed7255186b422a227769848e416152ea2c3
Recorded: 2026-12-01 21:18:22 +03:00

Tests executed on the local Windows host. Cluster devices use localhost; this is not a multi-host test.

## Multicore runtime and validation suite

```text

PASS: HelloMPJ four ranks
PASS: arguments and heap configurations
PASS: PingPong exchanges and invalid process counts
PASS: Scatter Gather data and invalid process counts
PASS: all four automated test groups
```

## multicore

```text
PASS: hello (multicore)
PASS: pingpong (multicore)
PASS: scatter-gather (multicore)
PASS: all three applications (multicore)
```

## niodev

```text
PASS: hello (niodev)
PASS: pingpong (niodev)
PASS: scatter-gather (niodev)
PASS: all three applications (niodev)
```

## native

```text
PASS: hello (native)
PASS: pingpong (native)
PASS: scatter-gather (native)
PASS: all three applications (native)
```

## hybdev

```text
PASS: hello (hybdev)
PASS: pingpong (hybdev)
PASS: scatter-gather (hybdev)
PASS: all three applications (hybdev)
```

All four runtime test groups and all twelve application/device combinations passed during this run.
