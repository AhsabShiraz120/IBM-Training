###### Task 1:

###### **Overview of Deployment Strategies**  

###### How do deployment strategies balance speed of delivery with system stability, and why is this trade-off critical in modern CI/CD pipelines?



Deployment strategies define how a new version of an application is released to users. They help balance speed and stability.



Fast deployment helps deliver new features quickly.

Careful deployment reduces the risk of failures affecting all users.

Strategies such as blue-green, canary, and feature flags allow teams to release changes gradually and safely.

This trade-off is important in CI/CD because applications are updated frequently, so a bad release can quickly affect many users.



###### **Blue-Green Deployment**  

###### In what ways does blue-green deployment reduce downtime, and what risks remain if database schema changes are involved?



Blue-green reduces downtime by keeping the old and new versions ready and switching traffic between them. However, incompatible database schema changes can make rollback difficult.



###### **Canary Releases**  

###### Why are canary releases considered safer than full rollouts, and how does traffic segmentation influence the reliability of feedback?



Canary releases are safer because the new version is tested with a small group before a full rollout. Traffic segmentation helps identify problems while limiting their impact.



###### **Dark Launching \& Shadow Traffic**  

###### How does shadow traffic help validate new features under real-world conditions, and what are the ethical considerations of dark launching?



Shadow traffic tests a new system using real requests without affecting the user-facing response. Dark launching must consider user privacy, security, and responsible use of real data.

###### 

###### **Feature Flags, Rollback \& Monitoring**  

###### How do feature flags act as safety nets during cutover, and why must monitoring be tightly integrated with rollback strategies to ensure resilience?



Feature flags provide a quick way to disable problematic features, while monitoring detects problems early. Together, they make deployments safer and allow fast recovery.



