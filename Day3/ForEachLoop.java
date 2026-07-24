import java.util.Scanner;

class ForEachLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] Customers = new String[5];

        for (int i = 0; i < 5; i++)
            Customers[i] = sc.nextLine();

        System.out.println("Printing the Customers name ");
        for (String v : Customers)
            System.out.println(v + " ");

        sc.close();
    }
}
