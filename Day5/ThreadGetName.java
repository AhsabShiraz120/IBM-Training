class MyThread extends Thread {

    MyThread(String name) {
        super(name);   
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " : " + i);
        }
    }
}

public class ThreadGetName {

    public static void main(String[] args) {

        MyThread t1 = new MyThread("Morning");
        MyThread t2 = new MyThread("Afternoon");
        MyThread t3 = new MyThread("Evening");

        t1.setPriority(Thread.MIN_PRIORITY);   
        t2.setPriority(Thread.NORM_PRIORITY);  
        t3.setPriority(Thread.MAX_PRIORITY);   

        t1.start();
        t2.start();
        t3.start();

        System.out.println("Hello World");
    }
}