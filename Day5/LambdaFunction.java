interface LamdaInterface {
    int operation(int a, int b);
    
}

public class LambdaFunction {

    public static void main(String[] args) {

        LamdaInterface add = (a, b) -> a + b;
        LamdaInterface multiply = (a, b) -> a * b;

        System.out.println("Sum = " + add.operation(10, 20));
        System.out.println("Product = " + multiply.operation(10, 20));
    }
}