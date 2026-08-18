**1. What distinguishes a Brownfield application from a Greenfield one in terms of constraints and opportunities?**



Brownfield application:



An existing application that needs to be modified or modernized.

Has existing code, databases, integrations, users, and business rules.

Modernization is constrained by legacy technology, technical debt, and dependencies.

Provides the opportunity to reuse existing functionality and business knowledge.



Greenfield application:



A completely new application built from scratch.

Has fewer legacy constraints.

Allows modern technologies, architectures, and design patterns to be selected freely.

However, all functionality and infrastructure must be developed from the beginning.



In short:

Brownfield = existing system + constraints + reuse opportunities

Greenfield = new system + flexibility + more development effort



**2. Why might modernization of a Brownfield system be more complex than building a Greenfield solution?**



Brownfield modernization is complex because the existing system may have:



Legacy code and technologies.

Unknown dependencies.

Technical debt.

Complex database structures.

Old integrations.

Business rules embedded in code.

Security and compliance constraints.



A Greenfield system does not have these legacy constraints, so its architecture can be designed cleanly from the beginning.



💼 Business Drivers

**3. How do business drivers such as cost reduction, agility, and compliance influence migration decisions?**



Business drivers determine why the organization should migrate.



Cost reduction: May encourage moving from expensive infrastructure to cloud-based services.

Agility: May encourage modernization using microservices, containers, or cloud-native services.

Compliance: May require improved security, auditing, data protection, or approved cloud environments.

Scalability: May encourage cloud migration to handle changing workloads.



Therefore, migration strategy should support the organization's business objectives, not just technical objectives.



**4. Can modernization be justified purely on technical grounds without business drivers? Why or why not?**



Usually, no.



Modernization requires significant investment, time, and organizational effort. Technical improvements such as upgrading an old framework may be valuable, but the organization generally needs a business justification.



For example:



Reduced operational cost.

Improved customer experience.

Faster delivery.

Better compliance.

Reduced operational risk.



Exam point: Technical benefits should ultimately be connected to measurable business value.



📊 Application Portfolio Assessment

**5. What is the purpose of conducting an application portfolio assessment before migration?**



Application portfolio assessment evaluates existing applications to determine:



Business importance.

Technical condition.

Dependencies.

Cost.

Risk.

Complexity.

Cloud readiness.

Appropriate migration strategy.



It helps organizations decide which applications to migrate, when to migrate them, and how to migrate them.



**6. How does inventorying applications and dependencies reduce risk during modernization?**



Creating an inventory provides visibility into:



Application → Database → API → External System → Infrastructure



It helps identify:



Applications that depend on each other.

Critical databases.

External integrations.

Shared services.

Infrastructure dependencies.



This prevents unexpected failures caused by migrating one component while another dependent component is still running in the old environment.



🔍 Discovery \& Mapping

**7. Why is mapping integration points critical when planning migration?**



Integration points show how an application communicates with:



Databases.

APIs.

Other applications.

Message queues.

External services.

Authentication systems.



Mapping them helps determine the correct migration sequence and prevents breaking communication between systems.



**8. How can overlooked dependencies derail a migration project?**



An overlooked dependency can cause:



Application failures.

Data synchronization problems.

API failures.

Authentication issues.

Performance degradation.

Unexpected downtime.



For example, if Application A depends on Database B and Database B is migrated without considering A, Application A may stop working.



⚖️ Technical Debt \& Stack Evaluation

**9. How does technical debt impact modernization strategy selection?**



Technical debt means accumulated problems caused by outdated technology, poor design, shortcuts, or difficult-to-maintain code.



High technical debt may make simple rehosting less useful because the organization would simply move the existing problems to a new environment.



It may instead justify:



Refactoring.

Replatforming.

Rebuilding.

Replacing the application.



Key idea:

More technical debt generally means greater need for modernization rather than simply moving the existing system.



**10. What role does evaluating runtime dependencies play in migration planning?**



Runtime dependencies include:



Java/JDK versions.

Operating systems.

Libraries.

Middleware.

Databases.

Application servers.

External services.



Evaluating them determines whether the application can run in the target environment and identifies components that need upgrading, replacing, or redesigning.



🗄 Database \& Infrastructure

**11. What are the main risks in database migration, and how can they be mitigated?**



Major risks:



Data loss.

Data corruption.

Downtime.

Compatibility problems.

Performance issues.

Schema differences.

Incorrect data conversion.



Mitigation:



Perform backups.

Validate data.

Test migration before production.

Use replication/synchronization where appropriate.

Perform reconciliation.

Have rollback plans.

Monitor the migrated database.



**12. How does hosting infrastructure assessment influence cloud-readiness decisions?**



Infrastructure assessment examines:



CPU and memory requirements.

Storage.

Network requirements.

Operating system.

Security.

Availability.

Scalability.

Existing virtualization.



It determines whether an application can be:



Rehosted directly.

Replatformed.

Containerized.

Refactored.

Rebuilt.

🔐 Security \& Compliance

**13. Why must security and compliance be reassessed during migration, even if the application was previously compliant?**



The target environment may introduce:



New network configurations.

New identity systems.

Different access controls.

New data-storage mechanisms.

New security responsibilities.

Different regulatory requirements.



Therefore, compliance in the old environment does not automatically guarantee compliance in the new environment.



**14. How does modernization affect risk posture?**



Modernization can reduce risk by:



Removing obsolete technologies.

Improving security controls.

Applying patches more easily.

Improving monitoring.

Increasing availability.

Improving disaster recovery.



However, it can also introduce new risks, such as:



Cloud misconfiguration.

New APIs.

Migration errors.

Configuration mistakes.

New third-party dependencies.



Therefore, security must be considered throughout modernization.



🔄 Migration Strategies — 6 R's

**15. How do the 6 R's of migration provide a framework for decision-making?**



The 6 R's provide different options for dealing with an existing application:



Rehost – Move the application with minimal changes.

Replatform – Make limited changes to use a better platform.

Refactor – Redesign/rewrite parts of the application for a modern architecture.

Repurchase – Replace the application with a commercial/SaaS product.

Retire – Remove an application that is no longer needed.

Retain – Keep the application where it is because migration is not currently justified.



They help organizations choose a migration strategy based on business value, technical complexity, cost, and risk.



**16. In what scenario would refactoring be preferable to rehosting?**



Refactoring is preferable when the organization wants significant improvements in:



Scalability.

Performance.

Maintainability.

Agility.

Cloud-native capabilities.



For example, a monolithic application that needs frequent scaling could be refactored into smaller services.



Rehosting would only move the existing application without significantly changing its architecture.



📈 Cost \& Effort Analysis

**17. How does TCO differ from upfront migration cost?**



Upfront migration cost is the immediate cost of moving the application.



It may include:



Development.

Migration tools.

Testing.

Consultants.

Infrastructure setup.



TCO (Total Cost of Ownership) considers the complete cost over a period of time, including:



Infrastructure.

Licensing.

Maintenance.

Support.

Operations.

Monitoring.

Security.

Migration costs.



Key difference:

Migration cost = initial cost

TCO = initial + ongoing costs



**18. Why is effort, complexity, and risk scoring essential for prioritization?**



Not every application has the same migration difficulty.



Scoring helps compare applications based on:



Effort: How much work is required?

Complexity: How complicated is the system?

Risk: What could go wrong?



For example:



Low effort + low risk + high business value = High migration priority



This creates a more objective basis for migration planning.



🗂 Prioritization \& Planning

**19. What factors determine wave planning for application migration?**



Migration waves can be planned based on:



Business criticality.

Application dependencies.

Technical complexity.

Migration effort.

Risk.

Team capacity.

Compliance requirements.

Business deadlines.

Testing requirements.



Applications are grouped into waves so they can be migrated in controlled stages.



**20. How does prioritization balance business urgency with technical feasibility?**



Business urgency identifies what needs to happen first.



Technical feasibility identifies what can realistically happen first.



For example:



A business-critical application may be urgent, but if it has many dependencies and high technical risk, it may need preparation before migration.



Therefore, prioritization balances:



Business Value + Urgency + Technical Feasibility + Risk



🏛 Target-State Architecture \& Patterns

**21. How does defining a target-state architecture guide modernization choices?**



Target-state architecture describes what the system should look like after modernization.



It defines:



Application architecture.

Cloud/platform choice.

Databases.

APIs.

Security.

Networking.

Deployment model.

Integration approach.



It prevents organizations from migrating applications without a clear destination.



Key idea:

First define where you want to go, then decide how to get there.



**22. Compare the Strangler Fig pattern with the Anti-Corruption Layer in terms of risk mitigation.**

Strangler Fig	Anti-Corruption Layer

Gradually replaces the legacy application	Protects the new system from legacy design

New functionality is built around the old system	Acts as a translation layer

Legacy components are removed over time	Legacy system can continue operating

Reduces big-bang migration risk	Reduces coupling between old and new systems

Useful for incremental modernization	Useful when integrating legacy and modern systems



Simple example:



Strangler Fig:

Old system → gradually replaced by → New system



Anti-Corruption Layer:

Old System ↔ Translation Layer ↔ New System



📦 Containerization \& Cloud-Readiness

**23. What are the key indicators that an application is cloud-ready?**



An application is more cloud-ready when it has:



Minimal dependency on specific physical servers.

Configurable externalized settings.

Automated deployment.

Stateless components where possible.

Well-defined APIs.

Container compatibility.

Scalable architecture.

Automated testing.

Good observability and monitoring.

Proper security controls.



**24. How does containerization support modernization goals?**



Containers package an application together with its required runtime dependencies.



Benefits include:



Consistent environments.

Easier deployment.

Portability.

Faster scaling.

Better resource utilization.

Easier CI/CD integration.

Reduced environment-related problems.



For example:



Application + Runtime + Dependencies → Container



The container can then run consistently across development, testing, and cloud environments.



📏 Success Metrics \& Roadmap

**25. Why are KPIs critical in measuring migration success?**



KPIs (Key Performance Indicators) provide measurable evidence of whether migration achieved its objectives.



Examples:



Cost reduction.

Application availability.

Performance improvement.

Deployment frequency.

Migration completion percentage.

Downtime.

Security incidents.

Customer satisfaction.



Without KPIs, it is difficult to determine whether modernization actually delivered business value.



**26. How does a migration roadmap align technical execution with business case justification?**



A migration roadmap connects:



Business Goal → Migration Strategy → Technical Work → Timeline → Expected Benefit



For example:



Goal: Reduce infrastructure cost

↓

Strategy: Cloud migration

↓

Execution: Rehost selected applications

↓

Timeline: Migration waves

↓

Result: Reduced operational cost



This ensures technical activities are connected to measurable business outcomes.



🛠 Tools \& Documentation

**27. What role do assessment tools play in reducing subjectivity during migration planning?**



Assessment tools can automatically collect and analyze information such as:



Application dependencies.

Infrastructure usage.

Runtime technologies.

Performance.

Compatibility.

Cloud readiness.

Estimated migration effort.



This provides data-driven evidence rather than relying only on personal assumptions.



**28. Why is documenting findings essential for stakeholder buy-in?**



Documentation provides a clear record of:



Current-state architecture.

Dependencies.

Risks.

Costs.

Migration strategy.

Priorities.

Expected benefits.

Assumptions.



It helps technical and business stakeholders understand why a particular migration decision was made.



It also improves:



Transparency.

Communication.

Accountability.

Decision-making.







##### **Redis \& Caching**





###### **Task 1:What is Redis used for  ? why ?**

Redis is an in-memory data store commonly used as a cache, session store, message broker, and fast key-value database.



Redis stores frequently accessed data mainly in RAM, which makes data access much faster than reading repeatedly from a traditional disk-based database.



Why is Redis used?

Caching

Stores frequently requested data in memory.

Reduces the number of database queries.

Improves application response time.

Session Management

Stores user login/session information.

Useful when multiple application servers need access to the same session data.

Fast Data Access

Since data is primarily stored in memory, read/write operations are very fast.

Message Queuing / Pub-Sub

Can be used for communication between applications or services.

Counters

Useful for likes, views, page visits, rate limiting, etc.





###### \*\*Task 2.\*\*Can you explain the architecture of Redis with a diagram?

&#x20;                ┌─────────────────┐

&#x20;                │     Client      │

&#x20;                │ Web / Mobile /  │

&#x20;                │   Application   │

&#x20;                └────────┬────────┘

&#x20;                         │

&#x20;                         │ Redis Commands

&#x20;                         ▼

&#x20;                ┌─────────────────┐

&#x20;                │   Redis Server  │

&#x20;                │                 │

&#x20;                │  Command Engine │

&#x20;                │       │         │

&#x20;                │       ▼         │

&#x20;                │   In-Memory      │

&#x20;                │   Data Store     │

&#x20;                │      (RAM)       │

&#x20;                └────────┬────────┘

&#x20;                         │

&#x20;                   Persistence

&#x20;                         │

&#x20;                         ▼

&#x20;                ┌─────────────────┐

&#x20;                │ Disk / Storage  │

&#x20;                │   RDB / AOF     │

&#x20;                └─────────────────┘

Redis uses a client-server architecture where applications communicate with a Redis server using commands. The Redis server stores data primarily in memory for fast access. Redis can also persist data to disk using mechanisms such as RDB snapshots and AOF logs.







###### **Task 3:What are the advantages of redis and also disadvantages?**





Disadvantages of Redis

1\. Memory Cost



Redis primarily uses RAM, which is more expensive and limited compared with disk storage.



2\. Data Loss Risk Depending on Configuration



If persistence is not properly configured, data that exists only in memory can be lost after a failure.



3\. Not Ideal for Every Type of Data



Redis is excellent for fast-access use cases but may not replace a relational database when complex relationships, joins, and sophisticated transactions are required.



4\. Memory Management



Large datasets can consume significant RAM and require careful memory management.



5\. Additional Infrastructure



Introducing Redis means another component that must be:



Deployed.

Monitored.

Secured.

Maintained









##### **DOCKER**

**Task 4:**

**Install docker in your system**

**Steps** 

**Download from https://www.docker.com/products/docker-desktop**

**Run installer**

**Enable hyper-v** 

**Restart the system**

**Check docker version in cmd** 

**docker –version**

**Done installed docker ..**











**Task 5:**

**Open docker from the start menu**

**Now check** 

**Docker version** 

**It should show** 

**Client and server version information like the below ss**







**Use command to pull image** 

**docker pull redis** 









**If pull is success** 









**Use the command to check  image**



**Docker images**

&#x20;











**Task 6:**



**Now run redis container**



**docker run --name myredis -p 6379:6379 -d redis**

**Myredis is the name of the container i m creating you can give ur own**

**-p 6379:6379  this will map the port no to th local host.**

**-d redis means we RE RUNNING IN detached mode..**



**Task 7:**

**Now will test the connection** 

**docker exec -it myredis redis-cli**





**Task 8:**

**Type Ping** 

**The output should be pong**

**Pong**





**Task 9:**

**127.0.0.1:6379> set mykey1 "hello Prasunamba from redis"**

**OK**

**127.0.0.1:6379> get mykey1**

**"hello Prasunamba from redis"**

**127.0.0.1:6379>**



**Task 10:**

**127.0.0.1:6379> incr counter**

**(integer) 1**

**127.0.0.1:6379> get counter**

**"1"**



**Task 11:**

**To run hashset you need to open redis - cli**

**How to do that** 

**Use command you will see redis if its working or else it will show exit status**

**docker ps -a**





**Now open another command promt** 

**And use** 

**HSET user:101 name "Prasunamba" email "Prasunamba.mk@gmail.com"**



**And get using** 

**hgetall user:101**







**Task 12:**

**List of ordered collections**

**LPUSH tasks "Task1"**

**LPUSH tasks "Task2"**

**LRANGE tasks 0 -1**



**Task 13:**

**Sets (unique value)**

**SADD customrs1 "Prasunamba" "Meher" "K"**

**SMEMBERS customrs1**

**SISMEMBER customrs1 "K"   (sismember is checking if the value exists or not.**





**Task 14:**

**In the same way can you check sorted set … zsets .. what are they ?why they are used ? how to use ? cn you try ?**

**Like zadd leaderboard 100 “Prasunamba”**



**What is a Sorted Set?**



**A Sorted Set, also called a ZSET, is a collection where every member has a score.**



**Redis automatically orders members based on their scores.**



**Why are Sorted Sets used?**



**They are useful when we need to maintain data in sorted/ranked order.**



**Common examples:**



**Leaderboards.**

**Player rankings.**

**Priority systems.**

**Scores.**

**Ranking users based on points.**





**Task 15:**

127.0.0.1:6379> set user:1 "Prasunamba"

OK

127.0.0.1:6379> exists user:1

(integer) 1

127.0.0.1:6379> del user:1

(integer) 1

127.0.0.1:6379> keys \*

1\) "user:101"

2\) "customrs"

3\) "user"

4\) "tasks"

5\) "customrs1"

127.0.0.1:6379> rename user:1 user:100

(error) ERR no such key

127.0.0.1:6379> rename user:2 user:100

(error) ERR no such key

127.0.0.1:6379> set user:1 "Prasunamba"

OK

127.0.0.1:6379> rename user:1 user:100

OK

127.0.0.1:6379> keys \*

1\) "user:100"

2\) "user:101"

3\) "customrs"

4\) "user"

5\) "tasks"

6\) "customrs1"

127.0.0.1:6379> expire session:123 10

(integer) 0

127.0.0.1:6379> expire session:123 10 ttl session:123

(error) ERR Unsupported option ttl

127.0.0.1:6379> SET session:123 "active"

OK

127.0.0.1:6379> expire session:123 10

(integer) 1

127.0.0.1:6379> ttl session:123

(integer) -2

127.0.0.1:6379> expire session:123 1000

(integer) 0

127.0.0.1:6379> ttl session:123

(integer) -2

127.0.0.1:6379> expire session:123 1000000

(integer) 0

127.0.0.1:6379> ttl session:123

(integer) -2

127.0.0.1:6379> get session:123

(nil)

127.0.0.1:6379>





**Task 16:**

&#x20;expire session:123 10000   // setting expiry to 10000

(integer) 1

127.0.0.1:6379> ttl session:123

(integer) 9993  // plz observe every time you check ttl it will decrease.

127.0.0.1:6379> ttl session:123

(integer) 9989

127.0.0.1:6379> ttl session:123

(integer) 9987

127.0.0.1:6379> ttl session:123

(integer) 9985

127.0.0.1:6379> ttl session:123

(integer) 9984

127.0.0.1:6379> ttl session:123

(integer) 9983

127.0.0.1:6379> ttl session:123

(integer) 9977

127.0.0.1:6379> PERSIST session:123  // checking if still persists or not 1 says yes 0 says expired.

(integer) 1





**Task 17:**

**How does Cache‑Aside balance freshness and performance, and what risks arise if the database is updated frequently?**



Cache-Aside improves performance by serving frequently accessed data from the cache while using the database as the source of truth. However, frequently updated databases can cause stale cache data, making proper TTL or cache invalidation essential.



**Task 18:In what type of workload would Write‑Behind caching introduce consistency challenges compared to Write‑Through?**

Write-Behind is problematic for workloads requiring strong consistency because database updates occur asynchronously. Financial transactions, inventory, and order processing are examples where temporary inconsistency or lost updates can be unacceptable.





**Task 19:Why might LFU eviction be more suitable than LRU eviction in recommendation systems?** 



LFU can be more suitable for recommendation systems because it retains frequently accessed or popular recommendations, whereas LRU focuses only on recent access. This can improve cache hit rates when popularity is relatively stable.



**Task 20:What are the trade‑offs between time‑based invalidation and event‑based invalidation?**



Time-based invalidation is simpler but may serve stale data until the TTL expires. Event-based invalidation provides better freshness but requires additional infrastructure and complexity to reliably process update events.



**Task 21:How would you design cache invalidation for a real‑time stock trading system?**



For a real-time stock trading system, I would prefer event-based cache invalidation/update because stock prices change frequently and stale data can be dangerous. A short TTL can act as a backup, while the authoritative transaction system remains the source of truth.



**Task 22:How does sharding in Redis clusters improve scalability, and what complexity does it add to key management?**



Redis sharding distributes keys across multiple nodes, improving memory capacity, throughput, and horizontal scalability. However, it adds complexity because keys must be distributed correctly, and multi-key operations may require related keys to be placed in the same hash slot.







