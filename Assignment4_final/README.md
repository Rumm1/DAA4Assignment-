# Combined Assignment 4 - Unified Project
This project consolidates code from three student archives into a single Maven project structure.

## What is included
- `graph.scc` - Tarjan SCC implementation (added here).
- `graph.topo` - Topological sort code copied from `topo_sort_project` archive.
- `graph.dagsp` - DAG shortest/longest path code & dataset generator copied from `DAAassignment.zip`.
- `graph.app.Main` - Minimal runner demonstrating SCC usage.
- Tests copied from student submissions (under `src/test/java`).

## Build & Run
Requires Java 11+ and Maven.
```
mvn -q -DskipTests=false test
mvn -q package
java -cp target/assignment4-combined-1.0-SNAPSHOT.jar graph.app.Main
```

## Notes
- I added a TarjanSCC implementation because one of the uploaded archives was a RAR (`zadanie.rar`) which could not be extracted in this environment. If you upload the third archive (or its contents), I will merge its sources and datasets into `/data` and update the project.
- The Topo and DAG code was copied with package adjusted to match `graph.topo` and `graph.dagsp`.
- Review the copied tests — they may need small adjustments to run in this unified layout.