import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumerExample {

    // Shared Buffer
    private static final Queue<String> buffer = new LinkedList<>();
    private static final int CAPACITY = 5;

    // ================= Producer =================
    static class Producer extends Thread {
        private final int id;

        public Producer(int id) {
            this.id = id;
        }

        @Override
        public void run() {
            try {
                for (int i = 1; i <= 10; i++) {
                    produce("Message " + i + " from Producer " + id);
                    Thread.sleep(500); // simulate work
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        private void produce(String message) throws InterruptedException {
            synchronized (buffer) {
                while (buffer.size() == CAPACITY) {
                    System.out.println("Buffer full. Producer " + id + " waiting...");
                    buffer.wait();
                }

                buffer.add(message);
                System.out.println("Produced: " + message);

                buffer.notifyAll();
            }
        }
    }

    // ================= Consumer =================
    static class Consumer extends Thread {
        private final int id;

        public Consumer(int id) {
            this.id = id;
        }

        @Override
        public void run() {
            try {
                while (true) {
                    consume();
                    Thread.sleep(800); // simulate work
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        private void consume() throws InterruptedException {
            synchronized (buffer) {
                while (buffer.isEmpty()) {
                    System.out.println("Buffer empty. Consumer " + id + " waiting...");
                    buffer.wait();
                }

                String message = buffer.poll();
                System.out.println("Consumed by Consumer " + id + ": " + message);

                buffer.notifyAll();
            }
        }
    }

    // ================= Main =================
    public static void main(String[] args) {

        // Create Producers
        Producer p1 = new Producer(1);
        Producer p2 = new Producer(2);

        // Create Consumers
        Consumer c1 = new Consumer(1);
        Consumer c2 = new Consumer(2);

        // Start Threads
        p1.start();
        p2.start();
        c1.start();
        c2.start();
    }
}
