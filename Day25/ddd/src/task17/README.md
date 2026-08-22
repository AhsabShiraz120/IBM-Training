# Task 17 — Enforcing Bounded Context Separation with Packages / Modules

## Package-level separation (implemented here)

- `task17.sales.Customer` and `task17.support.Customer` are two distinct
  classes that happen to share a name. Because they live in different
  Java **packages**, the compiler treats them as completely unrelated
  types — there is no accidental coupling, and consumers must explicitly
  import/qualify the one they mean (`task17.sales.Customer` vs
  `task17.support.Customer`).
- Each package only exposes what its own bounded context needs
  (`salesRegion`, `accountManager` vs `supportTier`, `ticketHistory`).
  Nothing is shared between them, which mirrors how Sales and Support
  would model "Customer" differently in the real business.

## Enforcing it further with the Java Module System (JPMS)

Packages alone only prevent naming collisions; they do **not** stop one
context from importing internal classes of the other. To make the
separation a hard compiler-enforced boundary (not just a convention),
each bounded context can be shipped as its own Java module with a
`module-info.java`, exporting only its public API:

```java
// sales module: module-info.java
module com.example.sales {
    exports com.example.sales.api;   // only the public contract is exported
    // com.example.sales.internal is NOT exported -> invisible to other modules
}
```

```java
// support module: module-info.java
module com.example.support {
    exports com.example.support.api;
}
```

With this setup:
- `com.example.support` cannot access `com.example.sales.internal.*` even
  if it appears on the module path, because unexported packages are not
  readable from outside the module (strong encapsulation).
- Integration between the two bounded contexts must go through their
  published `api` packages (or an explicit context-mapping layer, see
  Task 19's Anti-Corruption Layer), never through internal types.

This project uses plain packages for simplicity/compilation ease; the
snippets above show how the same boundary would be made stricter in a
real multi-module Maven/Gradle build.
