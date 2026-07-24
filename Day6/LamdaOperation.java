interface Calculator {
    int operation(int a, int b);
}

class LamdaOperation {
    public static void main(String[] args) {
        Calculator add = (a, b) -> {
            return a + b;
        };
        Calculator sub = (a, b) -> {
            return a - b;
        };
        Calculator mul = (a, b) -> {
            return a * b;
        };
        Calculator div = (a, b) -> {
            return a / b;
        };
        System.out.println("Addition: " + add.operation(10, 5));
        System.out.println("Subtraction: " + sub.operation(10, 5));
        System.out.println("Multiplication: " + mul.operation(10, 5));
        System.out.println("Division: " + div.operation(10, 5));
    }
}