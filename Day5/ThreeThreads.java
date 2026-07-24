class MyTask implements Runnable {

    String threadName;

    MyTask(String name) {
        threadName = name;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(threadName + " : " + i);
        }
    }
}

public class ThreeThreads {
    public static void main(String[] args) {

        Thread t1 = new Thread(new MyTask("Morning"));
        Thread t2 = new Thread(new MyTask("Afternoon"));
        Thread t3 = new Thread(new MyTask("Evening"));

        t1.start();
        t2.start();
        t3.start();
    }
}