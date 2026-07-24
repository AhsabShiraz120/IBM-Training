import java.util.ArrayList;

public class LambdaEvenOdd {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(4);
        list.add(6);
        list.add(7);
        list.add(9);

        list.forEach(num -> {
            if (num % 2 == 0)
                System.out.print(num + " Is Even"+"\n");
            else
                System.out.print(num + " Is Odd"+"\n");
        });
    }
}