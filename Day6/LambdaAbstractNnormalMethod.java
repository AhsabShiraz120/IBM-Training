@FunctionalInterface
interface MyInterface {

    // Abstract Method (SAM)
    abstract void show();

   
    // abstract void print(); Just one abstract method is allowed
   

    // Default Method 1
    default void display() {
        System.out.println("This is Default Method 1");
    }

    // Default Method 2
    default void message() {
        System.out.println("This is Default Method 2");
    }
}

public class LambdaAbstractNnormalMethod {

    public static void main(String[] args) {

        MyInterface obj = () -> {
            System.out.println("This is Abstract Method using Lambda");
        };

        obj.show();         // Abstract method
        obj.display();      // Default method 1
        obj.message();      // Default method 2

    }
}