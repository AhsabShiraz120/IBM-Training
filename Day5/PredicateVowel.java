import java.util.function.Predicate;
import java.util.function.Supplier;

public class PredicateVowel {
    public static void main(String[] args) {

        Predicate<Character> isVowel = ch ->
                "AEIOUaeiou".indexOf(ch) != -1;

        char ch = 'A';

        if (isVowel.test(ch)) {
            System.out.println(ch + " is a Vowel");
        } else {
            System.out.println(ch + " is a Consonant");
        }

        Supplier<String> supplier = () -> "Supplied Value";
        System.out.println(supplier.get());
    }
}