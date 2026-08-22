DAY 26 - 20th Aug 2026



UNDERSTANDING LEGACY AND MONOLITHIC APPLICATIONS



TASK 1



Why are legacy systems often resistant to change, and what risks do they pose to modernization efforts?



Answer:



Legacy systems are often resistant to change because they use old technologies, have tightly coupled components, outdated architecture, and poor documentation. Over many years, many changes may have been made to the system, making it difficult to understand.



Because different parts of the system are closely connected, changing one part can unexpectedly affect other parts.



The risks they pose to modernization efforts include:



\* Breaking existing functionality.

\* Data loss or corruption.

\* Integration failures.

\* High migration cost.

\* Hidden dependencies.

\* Business disruption.

\* Longer migration time.



In simple words, legacy systems are difficult to change because many old components are connected together, and even a small change can create unexpected problems.



TASK 2



What are common challenges when integrating legacy applications with modern platforms?



Answer:



Integrating legacy applications with modern platforms is difficult because old and new systems often use different technologies and communication methods.



Common challenges include:



\* Incompatible technologies.

\* Outdated APIs.

\* Different data formats.

\* Poor documentation.

\* Tightly coupled components.

\* Security limitations.

\* Performance issues.

\* Hidden dependencies.



Modern applications may use REST APIs, JSON, cloud services, and microservices, while legacy applications may depend on older technologies. Adapters or integration layers are often needed to connect them.



TASK 3



How does technical debt accumulate in monolithic systems?



Answer:



Technical debt accumulates when developers choose quick or temporary solutions instead of improving the design properly. In monolithic systems, many new features and fixes are added to the same large codebase over time.



This can result in:



\* Duplicated code.

\* Large classes.

\* Long methods.

\* Tight coupling.

\* Outdated dependencies.

\* Poor documentation.

\* Difficult maintenance.



As technical debt increases, making changes becomes slower, harder, and more expensive.



TASK 4



// Legacy monolithic example



class OrderService {



void processOrder(Order order) {





&#x20;  // validation, discount, inventory, email all here





}



}



// Q: Refactor this into a microservice-style design.

// Identify which responsibilities should be separated.



Answer:



The OrderService is handling too many responsibilities. This violates the Single Responsibility Principle (SRP).



The following responsibilities should be separated:



\* Order validation -> OrderValidationService.

\* Discount calculation -> DiscountService.

\* Inventory management -> InventoryService.

\* Email notification -> NotificationService.

\* Overall order coordination -> OrderService.



Example:



class OrderValidationService {

void validateOrder(Order order) {}

}



class DiscountService {

void calculateDiscount(Order order) {}

}



class InventoryService {

void updateInventory(Order order) {}

}



class NotificationService {

void sendOrderEmail(Order order) {}

}



The OrderService should only coordinate these services.



TASK 5



What is the difference between a bug and a code smell?



Answer:



A bug is an actual error that causes the application to behave incorrectly.



A code smell is a sign that the code has poor structure or design. It may still work correctly today, but it can become difficult to maintain or modify later.



Example:



A wrong calculation that gives an incorrect result is a bug.



A very large class containing many unrelated responsibilities is a code smell.



Bug = The application behaves incorrectly.



Code smell = The code works, but its design may create future problems.



TASK 6



Why is duplicated code considered harmful in long-term projects?



Answer:



Duplicated code means the same logic exists in multiple places.



It is harmful because every time the logic changes, developers must update every copy. If one copy is missed, the application can behave inconsistently.



Duplicated code also:



\* Increases maintenance effort.

\* Makes testing harder.

\* Increases the chance of bugs.

\* Makes the codebase larger.

\* Makes future changes more difficult.



TASK 7



What is Feature Envy, and how does it indicate poor object-oriented design?



Answer:



Feature Envy is a code smell where a method in one class uses the data and methods of another class more than its own class.



This usually means the method may belong in the other class.



It indicates poor object-oriented design because it causes:



\* High coupling.

\* Poor separation of responsibilities.

\* Difficult maintenance.

\* Reduced encapsulation.



A class should mainly work with its own data and responsibilities.



TASK 8



How do Shotgun Surgery and Divergent Change differ in their impact on maintainability?



Answer:



Shotgun Surgery happens when one change requires modifications in many different classes or files.



Example:

Changing one business rule requires updating ten classes.



Divergent Change happens when one class needs to be changed for many different reasons.



Example:

The same class changes for database logic, reporting, email, and business rules.



Difference:



Shotgun Surgery = One change affects many classes.



Divergent Change = One class changes for many reasons.



Both reduce maintainability and increase the chance of bugs.



TASK 9



// Code Smell: Duplicated Logic



if(user.getAge() > 18) {

System.out.println("Adult");

}



if(customer.getAge() > 18) {

System.out.println("Adult");

}



// Q: Refactor this duplication. What technique would you apply?



Answer:



The correct refactoring technique is Extract Method.



Example:



public void checkAdult(int age) {

if (age > 18) {

System.out.println("Adult");

}

}



Then reuse it:



checkAdult(user.getAge());

checkAdult(customer.getAge());



This removes duplicated logic.



Code Smell: Long Parameter List



public void createUser(String fn, String ln, String addr,

String city, String state,

String zip, String phone) {}



Q: Suggest a refactoring technique to improve readability.



Answer:



Use the Introduce Parameter Object technique.



Create a class that groups related parameters.



Example:



class UserDetails {

String firstName;

String lastName;

String address;

String city;

String state;

String zip;

String phone;

}



Then use:



public void createUser(UserDetails userDetails) {}



This improves readability and makes the method easier to maintain.



TASK 10



How does the Extract Method technique improve readability?



Answer:



Extract Method takes a large or complicated section of code and moves it into a separate method with a meaningful name.



Instead of one large method, the code is divided into smaller methods.



Example:



processOrder();



can call:



validateOrder();

calculateDiscount();

updateInventory();

sendNotification();



This improves readability, testing, and maintenance.



TASK 11



Code Smell: God Class



class BankSystem {



void createAccount() {}



void calculateInterest() {}



void generateReport() {}



void sendEmail() {}



}



// Q: Apply SRP. How would you split this class into smaller services?



Answer:



The BankSystem class has too many responsibilities.



Using the Single Responsibility Principle, it should be divided into:



\* AccountService -> createAccount().

\* InterestService -> calculateInterest().

\* ReportService -> generateReport().

\* EmailService -> sendEmail().



Each class should have one main responsibility.



Code Smell: Magic Number



double area = radius \* radius \* 3.14159;



// Q: Refactor using Replace Magic Number with Constant.



Answer:



Replace the magic number with a named constant.



Example:



private static final double PI = 3.14159;



double area = radius \* radius \* PI;



The named constant makes the code easier to understand and maintain.



TASK 12



What is a seam in legacy code, and why is it important for testing?



Answer:



A seam is a place in code where part of the behavior can be replaced or changed without modifying the entire system.



Seams are important because legacy code is often tightly coupled and difficult to test.



A seam allows a real dependency, such as a database, to be replaced with a mock or fake during testing.



This makes isolated testing possible.



TASK 13



How do test harnesses help in safely modifying legacy systems?



Answer:



A test harness is a collection of tests and supporting tools used to verify application behavior.



In legacy systems, it helps developers understand the current behavior before making changes.



It can:



\* Run existing functionality automatically.

\* Detect unexpected changes.

\* Verify current behavior.

\* Give confidence during refactoring.

\* Reduce the chance of breaking the system.



A test harness acts like a safety net.



TASK 14



Legacy code without tests



public double calculateDiscount(Customer c) {



if(c.isPremium()) return 0.2;



else return 0.1;



}



// Q: Write a characterization test for this method.

// How would you introduce a seam if the logic was buried deep in a large class?



Answer:



A characterization test records the current behavior of existing code before refactoring.



Example for a premium customer:



@Test

void premiumCustomerGets20PercentDiscount() {

Customer customer = new Customer();

customer.setPremium(true);





assertEquals(0.2, calculateDiscount(customer));





}



Example for a normal customer:



@Test

void normalCustomerGets10PercentDiscount() {

Customer customer = new Customer();

customer.setPremium(false);





assertEquals(0.1, calculateDiscount(customer));





}



These tests ensure the current behavior does not change.



If the logic is buried inside a large class, extract it into a separate method or class, such as DiscountService. This creates a seam because the new service can be replaced with a mock or fake during testing.



TASK 15



Legacy dependency



class ReportGenerator {



void generate() {



```

&#x20;  Database db = new Database();



&#x20;  db.query("SELECT \* FROM orders");

```



}



}



// Q: Refactor to allow dependency injection.

// How does this create a seam for testing?



Answer:



The ReportGenerator class directly creates the Database object, causing tight coupling.



Use Dependency Injection instead.



Example:



class ReportGenerator {



```

private Database db;



public ReportGenerator(Database db) {

&#x20;   this.db = db;

}



void generate() {

&#x20;   db.query("SELECT \* FROM orders");

}

```



}



Now the Database object is passed from outside.



In production, the real Database object can be provided.



During testing, a mock or fake Database object can be passed instead.



This creates a seam because the real dependency can be replaced during testing. The class can therefore be tested without connecting to the actual database.





TASK 16:



DOMAIN-DRIVEN DESIGN (DDD)



CONCEPTUAL



Q: Why is DDD considered a strategic design approach rather than just a technical one?



Answer:



Domain-Driven Design (DDD) is considered a strategic design approach because it focuses on understanding the business domain and business goals before deciding how the software should be designed.



DDD helps developers and business experts understand:



\* Business processes.

\* Business rules.

\* Important business concepts.

\* Different areas of the business.

\* Relationships between different business areas.



DDD is not only about writing classes or code. It is about designing software around the actual business domain.



In simple words:



DDD means understanding the business first and then designing the software around that understanding.



Q: How does DDD help align software models with business goals?



Answer:



DDD aligns software models with business goals by using business concepts directly in the software design.



Developers and business experts use a common understanding of the domain. This helps ensure that classes, services, and processes represent real business concepts.



For example, in a banking system, concepts such as:



\* Account.

\* Customer.

\* Transaction.

\* Payment.



can be represented directly in the software model.



This reduces the gap between what the business wants and what the software actually implements.



In simple words:



DDD makes the software structure closer to the real business structure.



CODING:



NOT INCLUDED AS REQUESTED.



TASK 17:



UBIQUITOUS LANGUAGE AND BOUNDED CONTEXTS



Q: What is Ubiquitous Language?



Answer:



Ubiquitous Language is a common language shared by developers, business experts, and other stakeholders when discussing a particular business domain.



The same business terms should have the same meaning in discussions, documentation, and code.



For example, in a banking system, everyone should understand what terms such as "Account", "Transaction", and "Customer" mean.



This reduces misunderstanding between technical and business teams.



In simple words:



Ubiquitous Language means using the same business terminology everywhere.



Q: What is a Bounded Context?



Answer:



A Bounded Context is a clearly defined boundary within which a particular domain model and its terminology have a specific meaning.



The same word can have different meanings in different bounded contexts.



For example:



Sales Context:

Customer may contain purchasing information.



Support Context:

Customer may contain support tickets and contact information.



Both use the word Customer, but the meaning and required information are different.



In simple words:



A bounded context defines where a particular model and its meaning apply.



CODING:



NOT INCLUDED AS REQUESTED.



TASK 18:



AGGREGATES, ENTITIES, AND VALUE OBJECTS



CONCEPTUAL



Q: Why must aggregates enforce invariants across their entities and value objects?



Answer:



An aggregate is a group of related objects that are treated as one unit for business operations.



An aggregate must enforce invariants because business rules need to remain valid whenever the aggregate is changed.



For example, an Order aggregate may have a rule that an order cannot have a negative quantity.



The aggregate root controls changes to the objects inside the aggregate and ensures that business rules are not violated.



In simple words:



The aggregate acts as a protector of business rules and keeps its data in a valid state.



Q: What is the difference between an entity and a value object in terms of identity and lifecycle?



Answer:



An Entity is an object that has a unique identity. Its identity remains the same even when its attributes change.



For example, a Customer with ID 101 is still the same customer even if the customer's name changes.



A Value Object does not have its own identity. It is identified by its values.



For example, two Money objects containing 1000 INR are considered equal if their values are the same.



Difference:



Entity:



\* Has unique identity.

\* Identity remains throughout its lifecycle.

\* Attributes can change.

\* Examples: Customer, Account, Order.



Value Object:



\* Has no unique identity.

\* Identified by its values.

\* Usually immutable.

\* Examples: Money, Address, Date Range.



CODING:



NOT INCLUDED AS REQUESTED.



TASK 19:



CONTEXT MAPPING



CONCEPTUAL



Q: What is the purpose of context mapping in DDD, and how does it help in system integration?



Answer:



Context mapping is used to understand and describe the relationships between different bounded contexts.



It helps identify how different parts of a system communicate and depend on each other.



Context mapping can show:



\* Which context provides information.

\* Which context consumes information.

\* How systems communicate.

\* Where translation between models is required.

\* Where dependencies exist.



This is especially useful when integrating different systems or bounded contexts.



In simple words:



Context mapping gives us a clear picture of how different business areas or systems interact with each other.



Q: Explain the difference between a Partnership and a Customer-Supplier relationship in context maps.



Answer:



Partnership:



A Partnership relationship exists when two teams or bounded contexts depend on each other and work together to achieve their goals.



Both sides coordinate changes because the success of one side depends on the other.



Customer-Supplier:



In a Customer-Supplier relationship, one context is the supplier and another context is the customer.



The supplier provides a service or data, while the customer consumes it.



The customer depends on the supplier, but the relationship is usually more one-directional than a partnership.



Difference:



Partnership:

Both sides cooperate and depend on each other.



Customer-Supplier:

One side provides a service and the other side consumes it.



CODING:



NOT INCLUDED AS REQUESTED.



TASK 20:



DECOMPOSING A MONOLITH INTO MICROSERVICES



CONCEPTUAL



Q: What challenges arise when decomposing a monolith into microservices without proper domain analysis?



Answer:



Decomposing a monolith without proper domain analysis can result in incorrect service boundaries.



Common challenges include:



\* Creating services that are too large.

\* Creating services that are too small.

\* High communication between services.

\* Tight coupling between microservices.

\* Duplicate business logic.

\* Distributed transaction problems.

\* Data consistency problems.

\* Increased operational complexity.

\* Difficult debugging.

\* Poor performance.



For example, if two services constantly need to communicate with each other to complete one simple business operation, they may have been incorrectly separated.



In simple words:



If we split a monolith without understanding the business properly, we may create many microservices that are still tightly connected. This makes the system more complicated instead of simpler.



Q: How does DDD guide the identification of microservice boundaries?



Answer:



DDD helps identify microservice boundaries by analyzing the business domain and dividing it into meaningful bounded contexts.



Each bounded context represents a specific business capability and can potentially become a microservice.



For example, a banking application may contain:



\* Account Management.

\* Transactions.

\* Notifications.

\* Payments.



These areas have different responsibilities and business rules, so they can potentially become separate services.



DDD helps identify boundaries based on:



\* Business capabilities.

\* Business rules.

\* Domain responsibilities.

\* Data ownership.

\* Bounded contexts.

\* Relationships between domains.



In simple words:



DDD says we should split microservices according to business responsibilities, not simply according to the number of classes or database tables.



