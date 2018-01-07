# Memento in Java

**Pattern type:** Behavioral (GoF).

The editor creates an opaque snapshot that callers can keep and return to restore the text.

## Design tradeoff

Snapshots simplify undo but retain earlier state for as long as callers hold them.

## Big O complexity

Save and restore take O(1) time and extra space per snapshot by sharing immutable strings. Retained text consumes space proportional to its length.

## Run the example and tests

```sh
javac MementoExample.java PatternTest.java
java MementoExample
java -ea PatternTest
```

Example output

```text
Draft
```
