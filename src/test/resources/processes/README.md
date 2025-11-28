# Process .bar Files

Place your Bonita process `.bar` files in this directory.

Example:
- MyProcess--1.0.bar
- OrderProcess--2.1.bar

The test classes will reference these files using:
```java
ProcessDefinition process = deployProcess("MyProcess--1.0.bar");
```
