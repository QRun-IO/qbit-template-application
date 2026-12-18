# Getting Started

This candidate uses Java 21 and was tested with Maven 3.9.11. Before building, make QQQ 4.3.0-RC.1 and the 3.0.0-RC.1 QBit parent and guardrails available in your local Maven repository. They are local release candidates.

1. Create a repository from this template, then clone the new repository.
2. In `pom.xml`, set your own `groupId`, `artifactId`, name, description, and version.
3. Use your IDE's package refactoring to rename `com.kingsrook.qbits.example` throughout `src/`. Rename the `Example*` classes and update their imports and references with the IDE's rename refactoring.
4. Update the QBit producer's `GROUP_ID` and `ARTIFACT_ID` to match your project. Maven supplies `VERSION` through a filtered properties file. If you rename this file, update the producer and both resource patterns in the POM. Give the metadata names their own stable names before combining the QBit with other examples.
5. Build the generated project:

```bash
mvn clean verify
```

The repository provides example Java sources; customization uses normal package/class refactoring. Keep example coordinates unpublished. The tests check registration, the Maven version and rejection of invalid configuration. After customizing, add tests for your QBit's behavior before setting up its publishing workflow.

## Register with a host application

The following uses the original example names; substitute the names chosen above:

```java
new ExampleAppQBitProducer()
   .withConfig(new ExampleAppQBitConfig()
      .withBackendName("rdbms"))
   .produce(qInstance, "my-application");
```

Register the configured backend in the host first. If you add table prefixes or multiple QBit instances, update related table references, possible-value-source names, and process/widget names consistently. A table prefix alone does not namespace all metadata.

[Tables and Relationships](01-tables-and-relationships.md) describes the model; the `processes/` and `widgets/` directories contain the remaining examples.
