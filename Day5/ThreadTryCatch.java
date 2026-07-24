class Mythread extends Thread {

    public void run() {

        try {
            System.out.println("Thread is running...");
            Thread.sleep(2000);
            System.out.println("Thread finished.");
        } catch (InterruptedException e) {
            System.out.println("Exception caught.");
        } finally {
            System.out.println("Thread is exiting.");
        }
    }
}

public class ThreadTryCatch {

    public static void main(String[] args) {

        Mythread t = new Mythread();
        t.start();
    }
}

