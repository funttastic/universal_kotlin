# Diagrams

## Modules Diagram

![Modules Diagram](modules.svg)

The diagram is generated from the registry of the modules by the `universalArchitecture` task:

```bash
./gradlew universalArchitecture

dot -Tsvg resources/architecture/diagram/modules.dot -o resources/architecture/diagram/modules.svg
```

The `modules.dot` file holds the Graphviz definition of the hierarchy, so it can also be rendered by any other
Graphviz tool.
