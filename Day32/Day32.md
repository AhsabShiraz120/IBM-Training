###### Task 1:

###### **☁️ Introduction to Cloud Computing Concepts**

###### 

###### Question: How does cloud computing differ from traditional 

###### on-premises IT infrastructure in terms of scalability and cost management?



Ans->Cloud computing provides IT resources like servers, storage, and databases over the internet. Unlike on-premises infrastructure, where we buy and maintain physical servers, cloud resources can be scaled up or down as needed. Cloud also follows a pay-as-you-use model, which can reduce upfront hardware costs.







###### **🌍 AWS Global Infrastructure (Regions \& Availability Zones)**

###### 

###### Question: Why is it important to deploy applications across multiple Availability Zones within a region?



Ans->Deploying an application across multiple Availability Zones (AZs) improves availability and fault tolerance. If one AZ has a failure, the application can continue running in another AZ.



###### **🔐 Identity and Access Management (IAM)**

###### Question: What is the principle of “least privilege” in IAM, and why is it critical for cloud security?



Ans->Least privilege means giving a user or application only the permissions they actually need. It is important because it reduces the damage that can happen if an account or application is compromised.



###### **💻 EC2 – Compute Basics**

###### 

###### Question: How does Amazon EC2 enable elasticity in application workloads compared to physical servers?



Ans->Amazon EC2 allows us to start or stop virtual servers whenever needed. We can add more servers when traffic increases and remove them when traffic decreases. This makes applications elastic compared to fixed physical servers.



###### **📦 S3 – Storage Basics**

###### 

###### Question: Why is Amazon S3 considered “object storage,” and how does it differ conceptually from block storage?



Ans->S3 is called object storage because it stores data as individual objects, such as files, along with their metadata. Unlike block storage, which stores data in fixed blocks and is commonly attached to a server like a disk, S3 is accessed through APIs.



###### **🌐 VPC – Networking Basics**

###### 

###### Question: What role does a subnet play in a VPC, and how does it affect the accessibility of resources?



A subnet is a smaller network inside a VPC. It helps decide where resources are placed and whether they can be accessed from the internet. For example, a public subnet can contain internet-accessible resources, while a private subnet is normally used for resources that should not be directly accessible from the internet.



###### **🗄️ RDS – Managed Database Basics**

###### 

###### Question: How does Amazon RDS reduce the operational burden of database management compared to self-hosted databases?



Amazon RDS manages many database tasks for us, such as backups, software updates, and maintenance. This reduces the work required compared to installing and managing a database server ourselves.



###### **🔒 Security Groups \& Basic Cloud Security**

###### 

###### Question: How do security groups function as virtual firewalls, and why are they stateful?



A security group acts like a virtual firewall for AWS resources such as EC2 instances. It controls which network traffic is allowed in and out. It is stateful, meaning if incoming traffic is allowed, the response traffic is automatically allowed back.



###### **🖥️ AWS CLI \& Console Basics**

###### 

###### Question: What are the advantages of using the AWS CLI over the AWS Management Console for managing resources?



The AWS CLI allows us to manage AWS resources using commands in a terminal. It is useful for automation, scripting, and quickly repeating tasks. The Console is more visual and easier for beginners, while the CLI is often better for automated and repeatable operations.

###### 

###### 



