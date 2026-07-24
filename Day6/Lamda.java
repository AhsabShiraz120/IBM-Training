
interface LamdaInterface {
 abstract   void Print();
}

class Lamda {
    public static void main(String[] args) {
        LamdaInterface d = () -> System.out.println("Hello");
        d.Print();
    }
}