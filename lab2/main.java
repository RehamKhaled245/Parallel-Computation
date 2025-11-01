// =========================
// Example 1: Extending Thread
// =========================
class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("Hello from MyThread");
    }
}

// =========================
// Example 2: Implementing Runnable
// =========================
class MyTask implements Runnable {
    @Override
    public void run() {
        System.out.println("Hello from MyTask");
    }
}

// =========================
// Main class
// =========================
public class main {
    public static void main(String[] args) {
        // ---- Using Thread subclass ----
        Thread t1 = new MyThread();
        t1.start();

        // ---- Using Runnable implementation ----
        Runnable task = new MyTask();
        Thread t2 = new Thread(task);
        t2.start();
    }
}
