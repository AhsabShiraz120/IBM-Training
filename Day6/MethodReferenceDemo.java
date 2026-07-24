import java.util.ArrayList;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class MethodReferenceDemo {

    public static void main(String[] args) {

        // 1. Static Method Reference
        BiFunction<Integer, Integer, Integer> max = Math::max;
        System.out.println("Maximum = " + max.apply(10, 20));

        // 2. Instance Method Reference
        Function<String, String> lower = String::toLowerCase;
        System.out.println("Lowercase = " + lower.apply("HELLO JAVA"));

        // 3. Constructor Method Reference
        Supplier<ArrayList<String>> list = ArrayList::new;
        ArrayList<String> names = list.get();

        names.add("Sam");
        names.add("IBM");

        System.out.println("ArrayList = " + names);
    }
}