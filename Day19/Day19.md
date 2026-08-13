###### Task 1:

###### What are wrapper class?

A wrapper class is a class that converts a primitive data type into an object.

| Primitive | Wrapper     |

| --------- | ----------- |

| `int`     | `Integer`   |

| `char`    | `Character` |

| `byte`    | `Byte`      |

| `short`   | `Short`     |

| `long`    | `Long`      |

| `float`   | `Float`     |

| `double`  | `Double`    |

| `boolean` | `Boolean`   |

Some Java features such as Collections (ArrayList, HashMap, etc.) work with objects, not primitive types.



###### Task 2: What do you understand by auto boxing and unboxing?



Autoboxing

Autoboxing means automatically converting a primitive into its wrapper object.



int primitive = 10;

Integer wrapper = primitive;



Java automatically converts:

int → Integer



Unboxing: Unboxing means automatically converting a wrapper object back into a primitive.



Integer wrapper = 20;

int primitive = wrapper;



Java automatically converts:

Integer → int



Easy way to remember

Autoboxing:  primitive → object

Unboxing:    object → primitive



###### Task 3: Can you create a  program to show the use of wrapper classes



public class WrapperDemo {



&#x20;   public static void main(String\[] args) {



&#x20;       // Primitive

&#x20;       int primitiveInt = 10;



&#x20;       // Autoboxing

&#x20;       Integer wrappedInt = primitiveInt;



&#x20;       // Explicit wrapper object

&#x20;       Integer objInt = Integer.valueOf(25);



&#x20;       // Unboxing

&#x20;       int unboxedInt = objInt;



&#x20;       System.out.println("Primitive: " + primitiveInt);

&#x20;       System.out.println("Wrapper: " + wrappedInt);

&#x20;       System.out.println("Object: " + objInt);

&#x20;       System.out.println("Unboxed: " + unboxedInt);

&#x20;   }

}



###### TASK 4: Where do we use wrapper classes?

Wrapper classes are mainly used when we need objects instead of primitive values.



1\. Collections: Collections cannot directly store primitives.



ArrayList<Integer> numbers = new ArrayList<>();

numbers.add(10);

numbers.add(20);



Here int values are automatically converted to Integer.



2\. Generics

Box<Integer> box;

Generics work with objects, so we use wrapper classes.



3\. Converting Strings: Wrapper classes provide useful methods.



int number = Integer.parseInt("100");

double value = Double.parseDouble("10.5");



4\. Utility methods

System.out.println(Integer.MAX\_VALUE);

System.out.println(Integer.MIN\_VALUE);



###### Task 5: Can you create  a program to show the difference between abstraction and encapsulation



Abstraction: Abstraction means hiding implementation details and showing only the required functionality.



Example:

abstract class Vehicle {



&#x20;   abstract void start();

}



class Car extends Vehicle {



&#x20;   @Override

&#x20;   void start() {

&#x20;       System.out.println("Car starts using engine");

&#x20;   }

}



The user only knows: car.start();

They don't need to know the internal implementation.



Encapsulation: Encapsulation means wrapping data and methods together inside a class and protecting the data using access modifiers.



class BankAccount {



&#x20;   private double balance;



&#x20;   public void deposit(double amount) {

&#x20;       if (amount > 0) {

&#x20;           balance += amount;

&#x20;       }

&#x20;   }



&#x20;   public double getBalance() {

&#x20;       return balance;

&#x20;   }

}



balance is private, so it cannot be directly accessed from outside.



###### Task 6:What is executor framework in Java 5?why do we use? Where do we use?

The Executor Framework was introduced in Java 5.It provides a high-level way to manage and execute multiple tasks using threads and thread pools.



Why do we use it?

Manages threads easily.

Reuses threads through thread pools.

Reduces the overhead of creating new threads.

Makes concurrent programming easier.

Can manage multiple tasks.

Can return results using Future.

Where do we use it?



Common examples:



Web servers

Banking applications

Background processing

File processing

Sending emails

Processing multiple requests

Parallel tasks



###### Task 7:

###### Can you explain.. Executor, executor service and executors? With sample program

Executor



Executor is an interface that provides a simple way to execute tasks.



Its main purpose is to separate task submission from how the task is executed.



The important method is:



execute()

ExecutorService



ExecutorService is an interface that extends Executor.



It provides more features for managing tasks and threads.



It can:



Submit tasks

Execute tasks

Manage task results

Cancel tasks

Shut down the executor



Important methods include:



submit()

execute()

shutdown()

shutdownNow()

Executors



Executors is a utility class used to create ExecutorService objects.



It provides methods to create different types of thread pools, such as:



newFixedThreadPool()

newSingleThreadExecutor()

newCachedThreadPool()



###### Task 8:When do we use callable interface with future?

We use Callable when a task needs to return a result or may throw an exception.



Runnable does not return a result, whereas Callable can return a result.



Future represents the result of a task that may be available in the future.



Flow:

Callable Task

&#x20;    ↓

ExecutorService

&#x20;    ↓

submit()

&#x20;    ↓

Future

&#x20;    ↓

get()

&#x20;    ↓

Result

Example:

Callable<Integer> task = () -> {

&#x20;   return 10 + 20;

};



Future<Integer> result = service.submit(task);



System.out.println(result.get());



Here:



Callable performs the task.

submit() submits the task.

Future holds the result.

get() retrieves the result.



###### Task 9:

###### how do we create ExecutorService, Submit Tasks, Manage Results and Shutdown Executor. 

###### Can you explain the flow 

The general flow is:



Step 1: Create ExecutorService



Create a thread pool using Executors.



Step 2: Create a Task



The task can be a Runnable or Callable.



Step 3: Submit the Task



Use:



submit()

Step 4: Manage the Result



If the task is a Callable, submit() returns a Future.



Use:



future.get()



to get the result.



Step 5: Shutdown



After completing the work, shut down the executor using:



shutdown()

Complete flow:

Create ExecutorService

&#x20;       ↓

Create Task

&#x20;       ↓

Submit Task

&#x20;       ↓

Future

&#x20;       ↓

Get Result

&#x20;       ↓

Shutdown ExecutorService



###### Task 10:Can you create programs which uses the concepts of character input output in file handling and buffer input output in file handling?



Java provides classes for reading and writing files.



Character I/O



Character I/O is used to handle character-based data, such as text.



Important classes:



FileReader → reads characters from a file.

FileWriter → writes characters to a file.



They are useful for simple text file operations.



Buffered I/O



Buffered I/O uses a buffer in memory while reading or writing data.



Important classes:



BufferedReader

BufferedWriter

Advantages of Buffered I/O:

Faster file operations.

Reduces the number of direct file access operations.

BufferedReader provides readLine() for convenient line-by-line reading.

Difference:

FileReader/FileWriter

&#x20;       ↓

Character-based file I/O



BufferedReader/BufferedWriter

&#x20;       ↓

Buffered character-based I/O

&#x20;       ↓

Better performance



###### Task 11:

###### What are objects ?

###### Why do we use them?

###### Can you show me the diagramatic representation of object with other classes.

11.49 to 11.52



Task 12:

Can you display the methods in Object class

Object is the root class of Java.



Every Java class directly or indirectly inherits from the Object class.



Important methods are:



Method	Purpose

toString()	Returns string representation of an object

equals()	Compares two objects

hashCode()	Returns hash code of an object

getClass()	Returns the runtime class of an object

clone()	Creates a copy of an object

wait()	Causes a thread to wait

notify()	Wakes one waiting thread

notifyAll()	Wakes all waiting threads

Important for exam:

Object

&#x20;├── toString()

&#x20;├── equals()

&#x20;├── hashCode()

&#x20;├── getClass()

&#x20;├── clone()

&#x20;├── wait()

&#x20;├── notify()

&#x20;└── notifyAll()



Note: finalize() is a historical/deprecated Object method and should not be used in modern Java.



###### Task 13:What are generics ? benefits of generics .. can you explain wit a code .



Generics allow us to specify the type of data that a class, method, or collection can work with.



They were introduced to provide type safety and code reusability.



For example:



ArrayList<Integer> numbers;



Here, Integer specifies that the list should contain Integer values.



Another example:



ArrayList<String> names;



Here, the list contains String values.



Benefits of Generics

1\. Type Safety



Generics prevent incompatible data from being added.



ArrayList<Integer> numbers = new ArrayList<>();



numbers.add(10);

// numbers.add("Hello");  // Compile-time error

2\. Code Reusability



The same generic class or method can work with different data types.



3\. No unnecessary type casting



Generics automatically provide the correct type when retrieving data.



4\. Compile-time error checking



Most type-related errors are detected during compilation rather than runtime.



Easy exam definition:



Generics are a Java feature that allows us to write reusable and type-safe code by specifying the data type at compile time.



Simple flow:

Generics

&#x20;  ↓

Specify Data Type

&#x20;  ↓

Type Safety

&#x20;  ↓

Less Casting

&#x20;  ↓

Reusable Code



###### Task 14:



**Explain why lambda expressions were introduced in Java 8.**

:Lambda expressions were introduced to make Java code shorter, cleaner, and easier to write, especially when working with functional interfaces and collections.

Before Java 8, we often had to create an anonymous class just to perform a small task. With lambda expressions, we can write that task in a much simpler way.



**What is a functional interface? Give two examples from the Java API.**

:A functional interface is an interface with exactly one abstract method and can be used with lambda expressions.



**Differentiate between Streams and Collections.**

| Collection                 | Stream                   |

| -------------------------- | ------------------------ |

| Stores data                | Processes data           |

| Data structure             | Processing mechanism     |

| Can add/remove elements    | Does not store elements  |

| Can be used multiple times | Generally used once      |

| Example: `ArrayList`       | Example: `list.stream()` |



**What problem does the Optional class solve?**

:Optional is a container that may contain a value or may be empty. It helps us handle missing values safely and reduces null-related errors.



**Why were default methods added to interfaces in Java 8?**

:Default methods were introduced in Java 8 mainly to allow developers to add new methods to existing interfaces without breaking existing implementations.

Before Java 8, if we added a new abstract method to an interface, every class implementing that interface would have to implement the new method.

With a default method, the interface can provide an implementation itself.



**What are method references and how do they improve readability?**

:Method reference is a shorthand notation for a lambda expression that calls an existing method.



**Describe the improvements in the Date-Time API compared to java.util.Date.**

| Old Date API                | Java 8 Date-Time API     |

| --------------------------- | ------------------------ |

| Less clear                  | Easier to understand     |

| Mutable                     | Mostly immutable         |

| Difficult date calculations | Easier date calculations |

| Poor time-zone handling     | Better time-zone support |

| Older design                | Modern API               |



**How does the Base64 API simplify encoding/decoding tasks?**

**:**The Base64 API provides ready-made methods for easily encoding and decoding data without implementing the Base64 algorithm ourselves.



**Give a real-world example where static methods in interfaces are useful.**

:Static methods in interfaces are useful for providing utility or helper functionality related to the interface. They can be called directly using the interface name without creating an object.



Real-world example: Payment



Imagine we have a Payment interface.



*interface Payment {*



&#x20;   *void pay(double amount);*



&#x20;   *static boolean isValidAmount(double amount) {*

&#x20;       *return amount > 0;*

&#x20;   *}*

*}*



Now we can call the static method directly using the interface name:



*public class Main {*



&#x20;   *public static void main(String\[] args) {*



&#x20;       *boolean valid = Payment.isValidAmount(500);*



&#x20;       *System.out.println(valid);*

&#x20;   *}*

*}*





###### **Task 15: Whats going on in this code snippet? Can you check .. can you imagine a traditional code for performing the same.**



*public record Customer(String name, int age) {}*

*public class RecordDemo {*

&#x20;   *public static void main(String\[] args) {*

&#x20;       *Customer c = new Customer("Prasunamba", 30);*

&#x20;       *System.out.println(c.name()); // Prasunamba*

&#x20;       *System.out.println(c);        // Customer\[name=Prasunamba, age=30]*

&#x20;   *}*

*}*



A record is a special type of class introduced in Java to represent immutable data in a simple and concise way. It is mainly used when a class is created only to store data.



The following code:



public record Customer(String name, int age) {}



automatically provides a constructor, accessor methods, equals(), hashCode(), and toString().



The accessor methods are called using the field name, such as c.name() and c.age(), instead of traditional getter methods like getName().



Code

public record Customer(String name, int age) {}



public class RecordDemo {

&#x20;   public static void main(String\[] args) {



&#x20;       Customer c = new Customer("Prasunamba", 30);



&#x20;       System.out.println(c.name());

&#x20;       System.out.println(c.age());

&#x20;       System.out.println(c);

&#x20;   }

}

Output

Prasunamba

30

Customer\[name=Prasunamba, age=30]

Traditional Approach



Without a record, we would have to create a normal class with fields, constructor, getters, toString(), equals(), and hashCode() manually.



Therefore, records reduce boilerplate code and are useful for simple data-carrying objects.



###### **Task 16:Can you extend this code for creating a fd child class.. Will it work? If not whats stopping to extend fd from Transaction..**



*public sealed class Transaction permits Credit, Debit {}*

*final class Credit extends Transaction {}*

*final class Debit extends Transaction {}*





A sealed class is a class that restricts which other classes are allowed to extend it.



The permits keyword is used to specify the classes that are allowed to inherit from the sealed class.



In this example:



public sealed class Transaction permits Credit, Debit



only Credit and Debit can directly extend Transaction.



If we try to create another child class such as FD without adding it to the permits list, the code will not compile.



Code

public sealed class Transaction permits Credit, Debit {}

final class Credit extends Transaction {}

final class Debit extends Transaction {}



If we try:

final class FD extends Transaction {}



it will give a compilation error because FD is not permitted to extend Transaction.



To allow FD, we need to modify the parent class:



public sealed class Transaction permits Credit, Debit, FD {}

final class Credit extends Transaction {}

final class Debit extends Transaction {}

final class FD extends Transaction {}



A direct subclass of a sealed class must also be declared as final, sealed, or non-sealed.









###### **Task 17: Can I write a switch case.. Like this also?... my traditional switch case is now parsing heterogeneous  data??????????????????????????????? How ???**



*static void process(Object obj) {*

&#x20;   *switch (obj) {*

&#x20;       *case String s -> System.out.println("String: " + s.toUpperCase());*

&#x20;       *case Integer i -> System.out.println("Integer x10: " + i \* 10);*

&#x20;       *default -> System.out.println("Unknown type");*

&#x20;   *}*

*}*



Traditional Java switch statements are generally used to compare a value with different cases. Modern Java also supports pattern matching with switch, which allows the switch statement to check the type of an object and automatically assign it to a variable.



This is useful when an Object can contain different types of data.







###### **Task 18:We dont know what threads do internally…** 

###### **And now these imaginary threads????????????????**

###### **Whats nonsense ? in this code..**



*import java.util.concurrent.Executors;*



*public class VirtualThreadDemo {*

&#x20;   *public static void main(String\[] args) {*

&#x20;       *try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {*

&#x20;           *executor.submit(() -> System.out.println("Running on virtual thread"));*

&#x20;       *}*

&#x20;   *}*

*}*



Virtual threads are not imaginary threads. They are real Java threads managed efficiently by the JVM. Their main advantage is that applications can handle large numbers of concurrent tasks with lower resource usage compared with creating the same number of platform threads.



###### **Task 19:**

1. ###### **What is a code smell and how does it differ from a bug or error?**

*A code smell is a characteristic of source code that indicates a possible design or maintainability problem.*

*A code smell does not necessarily mean that the program is incorrect. The program may work correctly, but the code structure may make it difficult to understand, maintain, modify, or extend.*

###### 

###### **2.Why are code smells considered indicators of deeper design problems?**

*Code smells often indicate that the responsibilities of the program are not properly organized.*

*For example, if one method contains hundreds of lines of code, it may indicate that the method is handling too many responsibilities.*

*Code smells are therefore useful warnings that the design may need improvement.*

###### 

###### **3.How do code smells affect maintainability, scalability, and readability of software?**

*Maintainability:*

*Smelly code is harder to modify and maintain because developers need more time to understand it.*



*Scalability:*

*Poorly designed code can make it difficult to add new features as the application grows.*



*Readability:*

*Large, complex, or duplicated code makes it harder for developers to understand the program.*

###### 

###### **4. Can you explain the difference between Long Method and Large Class smells?**

*| Long Method                            | Large Class                            |*

*| -------------------------------------- | -------------------------------------- |*

*| Too much code in one method            | Too many responsibilities in one class |*

*| Method becomes difficult to understand | Class becomes difficult to understand  |*

*| Solution: split into smaller methods   | Solution: split into smaller classes   |*





###### **5.How does Duplicated Code impact future development and bug fixing?**

*It creates problems during future development because when a requirement changes, developers have to find and modify every copy of that code. If one copy is missed, the application may behave inconsistently.*

*It also makes bug fixing harder. If a bug exists in duplicated code, the developer may need to fix the same bug in multiple places. Missing even one copy can leave the bug in the application.*





