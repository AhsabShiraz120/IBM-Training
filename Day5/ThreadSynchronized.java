class MyThread extends Thread {

    MyThread(String name) {
        super(name);
    }

    public synchronized void run() {
        System.out.println(getName() + " is running");
        Thread.dumpStack();
    }
}

public class ThreadSynchronized {

    public static void main(String[] args) {

        for (int i = 1; i <= 20; i++) {
            MyThread t = new MyThread("Thread " + i);

            System.out.println("Before start(): " + t.isAlive());

            t.start();

            System.out.println("After start(): " + t.isAlive());
        }
    }
}