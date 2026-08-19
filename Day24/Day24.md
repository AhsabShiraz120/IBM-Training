**🔹ORM Concepts and JPA**

**How does Object-Relational Mapping (ORM) bridge the gap between object-oriented programming and relational databases, and what role does JPA play in this process?**



ORM allows Java objects to be mapped to relational database tables. JPA provides standard APIs and annotations for persistence, while implementations such as Hibernate perform the actual ORM operations.



**🔹Hibernate Fundamentals**

**Why is Hibernate considered a powerful JPA implementation, and how does its caching mechanism improve application performance?**



Hibernate is a powerful JPA implementation because it provides ORM, automatic SQL generation, relationship management, transaction support, and caching. Caching reduces repeated database access and improves application performance.



**🔹 Entity Mapping and Relationships (1:1, 1:N, N:M)**

**Conceptually, how do different entity relationships (One-to-One, One-to-Many, Many-to-Many) affect database design and query complexity?**



Entity relationships determine how tables are connected and how joins are performed. One-to-one is generally simpler, one-to-many requires foreign-key relationships, and many-to-many usually requires a separate join table, making queries more complex.





**🔹 JPQL, Criteria API, and Native Queries**

**What are the trade-offs between using JPQL, Criteria API, and Native SQL queries in terms of readability, flexibility, and performance?**



JPQL provides readable, entity-based queries; Criteria API is useful for dynamically constructing queries; Native SQL provides maximum database-specific flexibility but reduces portability.



**🔹 Spring Data JPA Repositories**

**How does Spring Data JPA simplify repository implementation, and what risks come with relying heavily on derived query methods?**



Spring Data JPA simplifies repository development by providing ready-made CRUD operations and automatically generating queries from method names. However, excessive use of complex derived methods can make code difficult to read and maintain.







**Home task:**

**🔹 Transactions and Persistence Context**

**Why is the persistence context crucial in managing transactions, and how does it ensure consistency across multiple entity operations?**



The persistence context manages entity objects during a transaction and tracks their changes. At commit time, Hibernate synchronizes those changes with the database, helping maintain consistency.



**🔹 Lazy vs. Eager Loading and the N+1 Problem**

**How does the choice between lazy and eager loading impact application performance, and why does the N+1 problem occur?**



Lazy loading loads related data only when needed, while eager loading loads it immediately. Lazy loading can cause the N+1 problem when related data is accessed for many entities, resulting in one initial query plus multiple additional queries.



**🔹 Introduction to Database Schema Versioning**

**Why is schema versioning important in modern applications, and how does it support continuous integration and deployment?**



Database schema versioning tracks database changes as versioned migrations. It supports CI/CD by allowing database changes to be automatically and consistently applied across development, testing, staging, and production environments.



**🔹 Flyway: Versioned and Repeatable Migrations**

**What is the conceptual difference between versioned and repeatable migrations in Flyway, and when would you use each?**



Versioned migrations are used for ordered, one-time database changes, while repeatable migrations are used for objects such as views or procedures that should be reapplied whenever their definition changes.



**🔹 Liquibase: Changelogs and Changesets**

**How do Liquibase changelogs and changesets provide flexibility in managing database changes across environments?**



Liquibase changelogs organize database changes, while changesets represent individual changes. Liquibase tracks executed changesets, allowing the same database changes to be applied consistently across different environments and supporting automated deployments.





**Task 02: Distributed Caching Considerations**

**Q: How does replication lag in a distributed Redis cluster affect consistency, and what strategies can mitigate its impact on read-heavy applications?**



Replication lag can cause stale reads because replicas may not immediately contain the latest data from the primary. It can be mitigated by reading critical data from the primary, monitoring replica lag, and using replicas for workloads where eventual consistency is acceptable.



**Task 03**

**👥 Redis for Session Management**

**Q: Why is Redis preferred over traditional databases for session management in high-traffic web applications, and what risks arise if persistence is not configured?**



Redis is preferred for session management because it provides very fast in-memory access and can handle high traffic. If persistence is not configured, Redis data may be lost after a restart or failure, causing users' sessions to disappear.



**Task 04:**

**⚠️ Common Pitfalls: Stale Data \& Cache Stampede**

**Q: What is a cache stampede, and how can techniques like request coalescing or probabilistic early expiration help prevent it?**



A cache stampede occurs when a popular cache entry expires and many requests simultaneously access the database to reload the same data. Request coalescing allows only one request to reload the data, while probabilistic early expiration refreshes cache entries before they expire and spreads the load over time.



**Task 05::**

**🌍 Managing Migrations Across Environments**

**Q: Why is it critical to apply the same migration scripts sequentially across Dev, Test, Staging, and Production, and what risks arise if environments drift?**



Migration scripts must be applied sequentially across all environments to keep their database schemas consistent. Environment drift can cause deployment failures, unexpected application errors, and inconsistent testing results.



**🔄 Rolling Back and Handling Failed Migrations**

**Q: In what scenarios is a rollback preferable to a fix-forward approach, and how do tools like Liquibase and Flyway differ in supporting rollback strategies?**



Rollback is useful when a migration causes a critical problem and the previous database state must be restored. Liquibase provides strong explicit rollback support, while Flyway commonly follows a fix-forward approach using new migrations.





**⚡ Zero-Downtime Schema Changes (Expand/Contract Pattern)**

**Q: How does the expand/contract pattern ensure application availability during schema evolution, and what are the trade-offs of delaying the contract phase?**



Expand/contract allows schema changes without immediately removing the old structure. The old and new structures coexist temporarily, allowing continuous application availability. Delaying the contract phase improves safety but increases schema complexity and maintenance.



**📊 Data Migration and ETL Considerations**

**Q: What role does data validation (row counts, checksums, referential integrity) play in ETL-based migrations, and how can automation reduce human error?**





**🔄 Migrating Between Database Engines**

**Q: Why is datatype mapping a critical challenge when migrating between heterogeneous database engines, and how can mismatches impact application performance?**





**✅ Validating Data Integrity Post-Migration**

**Q: Beyond row count comparisons, what advanced techniques can be used to validate data integrity after migration, and why are application-level tests essential?**



Data integrity can be validated using checksums, referential-integrity checks, sampling, and business-rule validation in addition to row counts. Application-level tests are essential because they verify that the migrated database actually works correctly with real application operations.









