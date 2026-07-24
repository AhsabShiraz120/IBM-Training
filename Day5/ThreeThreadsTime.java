class MyTask implements Runnable {

    String threadName;

    MyTask(String name) {
        threadName = name;
    }

    public void run() {

        try {
            if (threadName.equals("Morning")) {
                Thread.sleep(2000);   
            } else if (threadName.equals("Afternoon")) {
                Thread.sleep(1000);   
            } else if (threadName.equals("Evening")) {
                Thread.sleep(0);      
            }
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        for (int i = 1; i <= 5; i++) {
            System.out.println(threadName + " : " + i);
        }
    }
}

public class ThreeThreadsTime {

    public static void main(String[] args) {

        Thread t1 = new Thread(new MyTask("Morning"));
        Thread t2 = new Thread(new MyTask("Afternoon"));
        Thread t3 = new Thread(new MyTask("Evening"));

        t1.start();
        t2.start();
        t3.start();
    }
}