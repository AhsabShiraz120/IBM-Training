##### **JAVA Testing**

###### **Task 1:What do you understand about integration testing?**

Integration testing is a type of software testing used to check whether multiple components or modules of an application work correctly together.

Unit testing usually tests one component in isolation, whereas integration testing checks the interaction between components.

For example, in a Spring Boot application, we can test the complete flow:

Controller → Service → Repository → Database

The purpose is to verify that these components communicate correctly and produce the expected result.





###### **Task 2: Where do you use it and when ?**

Integration testing is used when we want to verify the interaction between different parts of an application.



For example, in a Spring Boot application, it can be used to test:



Controller and Service interaction

Service and Repository interaction

Repository and Database interaction

REST API endpoints

Database operations

Communication between application components



Integration testing is generally performed after individual components have been unit tested and before the application is released to production.



Example



Suppose we have:



Client

&#x20;  ↓

Controller

&#x20;  ↓

Service

&#x20;  ↓

Repository

&#x20;  ↓

Database



An integration test can verify whether the request successfully travels through this complete flow

###### 

###### 

###### **Task 3:Can you write an integration test for your existing code ?**



For example 🎉

java

@SpringBootTest

@AutoConfigureMockMvc

class UserControllerIT {



&#x20;   @Autowired

&#x20;   private MockMvc mockMvc;



&#x20;   @Test

&#x20;   void testGetUser() throws Exception {

&#x20;       mockMvc.perform(get("/users/1"))

&#x20;              .andExpect(status().isOk())

&#x20;              .andExpect(jsonPath("$.name").value("Alice"));

&#x20;   }

}



###### **Task 4:**

###### **What are test containers?**

Testcontainers is a Java testing library that allows us to run real dependencies like PostgreSQL, MySQL, MongoDB, Redis, Kafka, etc. inside temporary Docker containers during testing.



Instead of using a mock database or installing PostgreSQL manually, Testcontainers starts a real PostgreSQL container for the test.



###### **Task 5:**

###### **When do we use ? and what is the need for test containers?**

We mainly use Testcontainers for integration testing when our application depends on external services.



Why do we need it?

Real database testing

We can test against a real PostgreSQL/MySQL database instead of a mock.

Same environment for everyone

Developers and CI/CD pipelines can use the same database version and configuration.

No manual installation

We don't need to manually install and configure PostgreSQL on the testing machine.

Isolated tests

Containers are created specifically for testing and can be removed afterward.

Find real integration problems

It can catch issues that mocks may not detect, such as SQL, schema, transaction, or database compatibility problems.

When should we use it?



Use Testcontainers when you want to test:



Application → Repository → Real PostgreSQL



rather than:



Application → Mock Database

###### 

###### **Task 6:**

###### **Can you write a piece of code for your existing application to see how test container works?**





Code sample:



java

@Testcontainers

class UserRepositoryIT {



&#x20;   @Container

&#x20;   static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15");



&#x20;   @Autowired

&#x20;   private UserRepository userRepository;



&#x20;   @Test

&#x20;   void testSaveUser() {

&#x20;       User user = new User("Alice");

&#x20;       userRepository.save(user);

&#x20;       assertEquals("Alice", userRepository.findById(user.getId()).get().getName());

&#x20;   }

}











###### 

###### **Task 7:**

###### **What is code coverage ?**

Code coverage is a metric that tells us how much of our application code is executed while running tests.

For example, if our application has 100 lines of code and our tests execute 80 lines, then:

Code Coverage = 80%



Common types of code coverage are:



Line Coverage → How many lines of code were executed.

Branch Coverage → How many if/else or decision paths were tested.

Method Coverage → How many methods were called during testing.

Condition Coverage → Whether different conditions (true/false) were tested.



###### **Task 8:What’s  the need for code coverage?**



Code coverage helps us understand which parts of our code are tested and which parts are not tested.



Need for Code Coverage:

Find untested code

It shows which lines, methods, or branches are not covered by tests.

Improve test quality

We can create additional tests for uncovered areas.

Find potential bugs

More tested code can help us discover problems earlier.

Increase confidence

High coverage gives us more confidence when changing or releasing the application.

Useful in CI/CD

Teams can set a minimum coverage requirement, such as 80%, before accepting a build.



##### REACT



###### Task 9:



Plz ensure your project is similar to the above structure .. need not have to be exactly same.



Now 1. We will reach out to the Web (Http / Ajax)



lets simulate a backend API call using fetch. In accountDetails.java class in useEffect..



we will use fetch

// we are Simulate backend API call (replace with real endpoint)

&#x20;   fetch("https://api.examplebank.com/accounts/12345")



Step 2:

Access the server from your application



Step 3:

Use routing to implement SPA.



###### **Task 10: What is Redux used for?**

Redux is a state management library used in React applications to store and manage application state in one central place.



Instead of keeping important data separately in many components, Redux allows us to maintain a centralized store.



###### **Task 11: Why do we need to maintain the state throughout the app..?**

We maintain application state centrally so that multiple components can access and update shared data without passing props through many intermediate components.

###### 

###### **Task 12: What is useSelector used for ?**

useSelector is a React-Redux hook used to access and read specific data from the Redux store inside a React component.





##### NODE



###### **Task 14:What is Node JS for?**

Node.js is a JavaScript runtime environment that allows us to run JavaScript outside the browser, mainly on the server side.



It is commonly used for:



Building backend/server applications

Creating REST APIs

Building real-time applications like chat applications

Working with databases

Creating web servers

Developing scalable applications



###### **Task 15: Why use Node Js?**

We use Node.js because:



Fast – It uses the V8 JavaScript engine.

Non-blocking – It can handle multiple requests efficiently using asynchronous operations.

Scalable – Suitable for applications with many users and requests.

Same language – JavaScript can be used for both frontend and backend.

Large ecosystem – npm provides thousands of ready-to-use packages.

Good for real-time applications – Useful for chat, notifications, live updates, etc.



###### **Task 16:**

###### **What are Common and modern modulus in Nodejs ?**





A module is a reusable piece of code that we can import and use in another file.



1\. CommonJS Modules

CommonJS is the traditional module system in Node.js.



It uses:

require() → to import

module.exports → to export



Example:

// math.js

function add(a, b) {

&#x20;   return a + b;

}



module.exports = { add };

// app.js

const { add } = require("./math");



console.log(add(10, 20));

2\. ES Modules (ESM)



ES Modules are the modern JavaScript module system.

They use:

export

import



Example:

// math.js

export function add(a, b) {

&#x20;   return a + b;

}

// app.js

import { add } from "./math.js";



console.log(add(10, 20));

CommonJS vs ES Modules

CommonJS	ES Modules

Traditional Node.js module system	Modern JavaScript module system

require()	import

module.exports	export

Common in older Node.js projects	Preferred for modern projects



Easy way to remember:



CommonJS → require() + module.exports

ES Modules → import + export





**HOME TASK**



**1. What is the difference between Node.js and a traditional web server like Apache or Nginx?**



Node.js is a JavaScript runtime that can be used to build a server and backend applications.



Apache/Nginx are traditional web servers mainly used to serve web pages, files, reverse proxy requests, etc.



Node.js	Apache/Nginx

Runs JavaScript on the server	Primarily web/server infrastructure

Uses event-driven architecture	Traditionally process/thread/event based depending on server

Good for APIs and real-time apps	Excellent for serving static files and reverse proxying

Uses npm packages	Uses server modules/configuration



Simple answer: Node.js lets us build the server using JavaScript, while Apache/Nginx are dedicated web-server software.



**2. Explain the event-driven architecture of Node.js.**



Node.js works based on events.



When something happens, such as:



A request arrives

A file is read

A database operation finishes



Node.js receives the event and runs the related function.



Example:



const fs = require("fs");



fs.readFile("data.txt", "utf8", (err, data) => {

&#x20;   console.log(data);

});



console.log("Done");



Node.js starts reading the file and doesn't wait. When reading finishes, the callback runs.



Simple answer: Node.js responds to events and executes the appropriate function when the event occurs.



**3. How does the single-threaded model in Node.js handle concurrency?**



Node.js mainly uses one JavaScript thread.



Instead of creating a new thread for every request, it uses the event loop to manage many operations.



For example:



Request 1 → Database → waiting

Request 2 → File → waiting

Request 3 → API → waiting



&#x20;         ↓

&#x20;     Event Loop

&#x20;         ↓

&#x20;   Handle completed work



So Node.js can handle many requests without creating a separate JavaScript thread for each one.



Simple answer: Node.js handles concurrency by using one main thread with an event loop and asynchronous I/O.



**4. What is the role of the V8 engine in Node.js?**



V8 is the JavaScript engine developed by Google.



It is used by Chrome and Node.js.



Its main job is to execute JavaScript code.



JavaScript Code

&#x20;      ↓

&#x20;   V8 Engine

&#x20;      ↓

&#x20;Machine Code

&#x20;      ↓

&#x20;   Execution



Simple answer: V8 converts and executes JavaScript code very quickly.



**5. Why is Node.js considered non-blocking?**



Node.js is called non-blocking because it doesn't normally wait for slow operations such as:



Reading files

Database queries

Network requests



Instead, it starts the operation and continues doing other work.



Example:



fs.readFile("data.txt", () => {

&#x20;   console.log("File completed");

});



console.log("Hello");



Output can be:



Hello

File completed



Node.js didn't wait for the file operation to finish.



Simple answer: Node.js starts I/O operations and continues executing other code instead of waiting.



**6. What is the difference between callbacks, promises, and async/await?**



All three are ways to handle asynchronous operations.



Callback



A function is passed to another function and called later.



getData((data) => {

&#x20;   console.log(data);

});

Promise



A Promise represents a future result.



getData()

&#x20;   .then(data => console.log(data))

&#x20;   .catch(error => console.log(error));

Async/Await



A cleaner way to work with Promises.



async function getResult() {

&#x20;   try {

&#x20;       const data = await getData();

&#x20;       console.log(data);

&#x20;   } catch (error) {

&#x20;       console.log(error);

&#x20;   }

}



Easy to remember:



Callback   → function later

Promise    → future result

Async/Await → cleaner Promise syntax



**7. How does the event loop work, and what are its phases?**



The event loop continuously checks whether there is work that needs to be executed.



A simplified flow is:



JavaScript Code

&#x20;     ↓

&#x20;  Event Loop

&#x20;     ↓

Pending asynchronous operations

&#x20;     ↓

Callbacks are executed



The major event-loop phases include:



Timers → setTimeout() and setInterval()

Pending callbacks

Poll → handles I/O events

Check → setImmediate()

Close callbacks → handles closing events



There are also special queues such as the process.nextTick() queue, which is processed with very high priority.



Simple answer: The event loop continuously checks for completed asynchronous work and executes its callbacks.



**8. What is the difference between process.nextTick() and setImmediate()?**



Both schedule a function to run later, but they have different behavior.



process.nextTick()



Runs very soon, before the event loop continues to its next phase.



process.nextTick(() => {

&#x20;   console.log("nextTick");

});

setImmediate()



Runs during the check phase of the event loop.



setImmediate(() => {

&#x20;   console.log("setImmediate");

});



Simple difference:



process.nextTick() → runs earlier

setImmediate() → runs in the check phase



**9. How does Node.js handle I/O operations asynchronously?**



I/O means operations such as:



Reading files

Database requests

Network requests



Node.js starts the operation and doesn't block the main JavaScript thread.



The underlying Node.js system, including libuv, handles the asynchronous work. When it is completed, the result is made available to Node.js and the callback/promise continuation can execute.



Node.js

&#x20;  ↓

Start I/O

&#x20;  ↓

Continue other work

&#x20;  ↓

I/O finishes

&#x20;  ↓

Callback/Promise runs



Simple answer: Node.js delegates I/O work and continues executing other JavaScript instead of waiting.



**10. How does the require() function work internally?**



require() is mainly associated with CommonJS modules.



When we write:



const fs = require("fs");



Node.js:



Looks for the requested module.

Loads the module.

Executes the module.

Gets its exported value.

Returns that value.



For example:



const math = require("./math");



Node.js loads math.js and gives us whatever it exported.



Simple answer: require() loads another module/file and returns its exported content.



11\. What is the purpose of package.json and package-lock.json?

package.json



It contains information about our Node.js project.



For example:



{

&#x20; "name": "my-app",

&#x20; "version": "1.0.0",

&#x20; "dependencies": {

&#x20;   "express": "^5.1.0"

&#x20; }

}



It can contain:



Project name

Version

Scripts

Dependencies

Dev dependencies

package-lock.json



It records the exact versions of installed packages and their dependencies.



This helps make sure that different developers install consistent versions.



Easy way to remember:



package.json → What packages does my project need?

package-lock.json → What exact versions were installed?



**12. Explain the difference between dependencies and devDependencies in npm.**

**Dependencies**



Packages required for the application to run.



Example:



npm install express



Express would normally be a dependency.



"dependencies": {

&#x20;   "express": "^5.1.0"

}

devDependencies



Packages mainly needed during development or testing, not normally required for the application to run in production.



Example:



npm install --save-dev nodemon

"devDependencies": {

&#x20;   "nodemon": "^3.0.0"

}



Easy way to remember:



dependencies

&#x20;     ↓

Needed to RUN the application



devDependencies

&#x20;     ↓

Needed to DEVELOP/TEST the application

