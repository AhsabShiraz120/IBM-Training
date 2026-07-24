
public class PolymorpismOverloading {

    void method(int i, int j) {
        System.out.println(i + j);
    }

    void method(String s, int age) {
        System.out.println("name " + s + " age " + age);
    }

    public static void main(String[] args) {
        PolymorpismOverloading obj = new PolymorpismOverloading();
        obj.method(12, 20);
        obj.method("Sam", 20);
    }
}
