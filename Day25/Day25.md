###### **Task 1**

###### 

###### **Cloud-Native \& 12-Factor Alignment**

###### **1>How does the 12-Factor App methodology ensure that applications remain portable and resilient across different cloud environments?**



The 12-Factor methodology improves portability by keeping configuration, dependencies, and external services separate from application code. Stateless processes and scalable architecture also make the application easier to deploy and scale across different cloud environments.





###### **Configuration \& Dependencies**

###### **Why is externalizing configuration (including secrets in Spring Boot profiles) critical for maintaining dev/prod parity, and how does it differ from dependency management?**

###### 

Externalized configuration allows the same application code to run in different environments with different settings. Dependency management defines the libraries required by the application. Configuration changes by environment, while dependencies define what the application needs to run.

###### 

###### 

###### 

###### **Task 2:**

###### **What Makes an Application Cloud-Native**

###### **How does cloud-native design differ from traditional monolithic application design in terms of scalability and resilience?**

Traditional monolithic applications usually scale as one large unit, while cloud-native applications can scale individual services independently. Cloud-native design also improves resilience because failure of one service does not necessarily bring down the entire application.







###### **Why is containerization considered a key enabler of cloud-native applications?**



Containerization packages an application and its dependencies into a portable unit. This makes applications easier to deploy, scale, and move between different environments.





###### **Introduction to the 12-Factor App Methodology**

###### **How does the 12-Factor methodology ensure portability across cloud platforms?**



The 12-Factor methodology promotes portability by keeping configuration and external services separate from application code and by making applications stateless and self-contained.



###### **Which factors directly address developer productivity versus operational stability?**

Developer-focused factors make development and deployment consistent, while operational factors make applications easier to scale, monitor, recover, and maintain.





###### **📦 Code \& Configuration**

###### **Codebase and Dependency Management**

###### **Why is maintaining a single codebase with multiple deploys critical for consistency?**



A single codebase ensures that all environments are built from the same source, reducing inconsistencies and deployment problems.



###### **How does explicit dependency declaration improve application reliability?**



Explicit dependency declaration makes builds predictable and ensures that all environments use the required libraries and versions.



###### **Externalized Configuration**

###### **Why should configuration be externalized instead of hardcoded in the application?**



Configuration should be externalized so environment-specific settings can change without modifying application code.





###### **How does externalized configuration support dev/prod parity?**



The same application code is used in both environments.



Only the configuration changes.



Same Code

&#x20;  ↓

Dev configuration → Development

Prod configuration → Production



This reduces differences between environments\*\*.\*\*



###### **🔗 Services \& Resources**

###### **Backing Services as Attached Resources**

###### **Why should backing services (like databases or queues) be treated as attached resources?**



Treating databases, queues, Redis, and other services as attached resources makes them easier to replace, migrate, and manage independently from the application.





###### **How does this principle simplify migration between environments?**



Only the connection configuration needs to change.

Dev:

DB\_URL=dev-db



Production:

DB\_URL=prod-db

The application code remains unchanged.



###### **Build, Release, Run Separation**

###### **Why is it important to separate build, release, and run stages in deployment pipelines?**



These are three different stages:



Build → Create application

Release → Combine application + configuration

Run → Execute application



Keeping them separate makes deployments predictable and easier to manage.





###### **How does this separation reduce risk during production deployments?**



Separating build, release, and run makes deployments repeatable and reduces the chance of unexpected changes during production deployment.







###### **⚡ Processes \& Scaling**

###### **Stateless Processes and Statelessness**

###### **Why is statelessness essential for horizontal scaling in cloud-native systems?**



Statelessness allows any instance to handle any request, making it easy to add or remove instances and achieve horizontal scaling.





###### **How can session data be managed in a stateless architecture?**



Session data can be stored externally.



For example:



Application Servers

&#x20;      |

&#x20;      ↓

&#x20;    Redis

&#x20;      |

&#x20;      ↓

Session Data



Other options include databases or token-based authentication such as JWT.



###### **Port Binding and Self-Contained Services**

###### **Why does the 12-Factor methodology recommend port binding for service exposure?**



Port binding allows an application to expose itself as a standalone service, making it easier to run and deploy independently.





###### **How does port binding enable microservices to remain self-contained?**

Each microservice can listen on its own port.



User Service       → 8081

Account Service    → 8082

Payment Service    → 8083



Each service can run independently.



###### **Concurrency and Scaling Out**

###### **How does process concurrency differ from vertical scaling?**



Process concurrency means running multiple instances/processes.



Instance 1

Instance 2

Instance 3



Vertical scaling means increasing the power of one machine.



Small Server

&#x20;    ↓

More CPU + RAM

&#x20;    ↓

Large Server



###### **Why is scaling out preferred over scaling up in cloud-native systems?**



Scaling out adds more application instances, while scaling up increases the resources of one machine. Cloud-native systems generally prefer scaling out because it improves scalability and availability.



###### **🛑 Reliability \& Parity**

###### **Disposability and Graceful Shutdown**

###### **Why should processes be disposable in cloud-native environments?**



Cloud platforms may frequently:



Start instances

Stop instances

Restart containers

Replace unhealthy instances



Applications should therefore be designed to start and stop quickly.





###### **How does graceful shutdown improve reliability during scaling events?**



Graceful shutdown allows an application to finish or safely handle existing requests before stopping.



Shutdown signal

&#x20;     ↓

Stop accepting new requests

&#x20;     ↓

Finish existing requests

&#x20;     ↓

Close resources

&#x20;     ↓

Shutdown



This prevents incomplete operations and errors.



###### **Dev/Prod Parity**

###### **Why is minimizing differences between development and production environments critical?**



Dev/prod parity reduces environment-related bugs because the application is tested in conditions similar to production.





###### **How does continuous deployment support dev/prod parity?**



**Continuous deployment uses automated pipelines to build, test, and deploy applications consistently.**



Code

&#x20;↓

Build

&#x20;↓

Test

&#x20;↓

Deploy



The same process is used repeatedly, reducing manual differences.



###### **📊 Observability \& Config**

###### **Logs as Event Streams**

###### **Why should logs be treated as event streams rather than files?**



Logs should be treated as event streams so they can be collected, processed, and monitored centrally instead of depending on individual server files.



###### **How does centralized log aggregation improve debugging in distributed systems?**



Logs from multiple services can be searched in one place.



For example:



Order Service

Payment Service

User Service

&#x20;      ↓

Central Log System



Developers can trace a request across multiple services.



###### **Externalizing Config \& Secrets in Spring Boot (Profiles)**

###### **How do Spring Boot profiles help manage environment-specific configurations?**



Spring Boot supports profiles such as:



application-dev.properties

application-test.properties

application-prod.properties



Example:



\# application-dev.properties

server.port=8080

\# application-prod.properties

server.port=9090



The appropriate profile is selected when the application runs.



###### **Why should secrets be externalized instead of stored in application code?**



Never put passwords/API keys directly into Java code.



Bad:



String password = "mypassword123";



Better:



Environment variable

Secret manager

External configuration



This protects sensitive information and prevents accidentally committing secrets to Git.



###### **Health, Readiness and Liveness Endpoints (Actuator)**

###### **What is the difference between readiness and liveness probes in Spring Boot Actuator?**



Liveness checks whether the application is alive and functioning. If liveness fails, the platform may restart the application. Readiness checks whether the application is ready to receive traffic. If readiness fails, the platform can temporarily stop sending traffic to that instance.





###### **How do health endpoints contribute to automated monitoring and alerting?**

###### 

Health endpoints provide information about the current state of the application and its dependencies. Monitoring systems can regularly check these endpoints. If an application becomes unhealthy or unavailable, the system can automatically generate alerts or take corrective actions such as restarting or removing the instance from traffic.



###### 

###### 

###### 

###### 

###### 

###### **—----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------**

###### **Home task:**

###### **Statelessness \& Scaling**

###### **In what ways do stateless processes and port binding enable horizontal scaling and self-contained services in microservice architectures?**



Stateless processes do not keep important session or user information inside a particular application instance. Therefore, any instance can handle any request. This makes it easy to add or remove instances when traffic changes. Port binding allows each microservice to expose its functionality through its own network port. Together, statelessness and port binding make microservices independently deployable, scalable, and self-contained.





###### **Lifecycle \& Observability**

###### **How do disposability, graceful shutdown, and health/readiness/liveness endpoints (via Actuator) collectively improve reliability in cloud-native deployments?**



Disposability allows application instances to be started, stopped, replaced, and restarted easily. Graceful shutdown ensures that existing requests are handled safely before an instance stops. Liveness checks whether the application is still running, while readiness checks whether it is ready to receive traffic. Together, these features help the cloud platform detect unhealthy instances, avoid sending traffic to unavailable services, and safely replace or restart instances.



###### **Operational Insight**

###### **Why are logs treated as event streams in cloud-native systems, and how does this approach differ from traditional logging in monolithic applications?**



Cloud-native applications can have many services and containers running on different machines. Therefore, logs are treated as event streams so they can be continuously collected and sent to a centralized logging system. In a traditional monolithic application, logs are often stored in local files on a single server. Centralized event-based logging makes it easier to monitor, search, and debug distributed applications.

