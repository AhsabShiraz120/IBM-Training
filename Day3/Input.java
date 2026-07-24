import java.util.Scanner;

public class Input {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String loginId = "";
        String password = "";

        while (!(loginId.equals("Prasunamba") && password.equals("4321"))) {

            System.out.print("Enter Login ID: ");
            loginId = sc.nextLine();

            System.out.print("Enter Password: ");
            password = sc.nextLine();

            if (loginId.equals("Prasunamba") && password.equals("4321")) {
                System.out.println("Welcome!");
            } else {
                System.out.println("Invalid Login ID or Password.");
            }
        }

        sc.close();
    }
}