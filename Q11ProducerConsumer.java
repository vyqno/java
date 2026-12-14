public class Q11ProducerConsumer {
    static class Buffer {
        private int value;
        private boolean full;
        synchronized void put(int next) throws InterruptedException {
            while (full) wait();
            value = next;
            full = true;
            System.out.println("Produced: " + next);
            notify();
        }
        synchronized int take() throws InterruptedException {
            while (!full) wait();
            int result = value;
            full = false;
            System.out.println("Consumed: " + result);
            notify();
            return result;
        }
    }
    public static void main(String[] args) throws InterruptedException {
        Buffer buffer = new Buffer();
        Thread producer = new Thread(() -> {
            try { for (int i = 1; i <= 10; i++) buffer.put(i); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        Thread consumer = new Thread(() -> {
            try { for (int i = 1; i <= 10; i++) buffer.take(); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        producer.start(); consumer.start();
        producer.join(); consumer.join();
        System.out.println("Done");
    }
}
