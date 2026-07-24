public class BreakContinue {

    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {

            if (i == 2) {
                System.out.println("Using Continue " + i);
                continue;
            }

            if (i == 4) {
                System.out.println("Using Break " + i);
                break;
            }

            System.out.println(i);
        }
    }
}