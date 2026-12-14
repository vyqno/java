public class Q09SharedCounter {
    static class Counter {
        int value;
        void increment() { synchronized (this) { value++; } }
    }
    static class ThreadWorker extends Thread {
        final Counter counter;
        ThreadWorker(Counter counter) { super("Thread subclass"); this.counter = counter; }
        @Override public void run() { for (int i = 0; i < 1000; i++) counter.increment(); }
    }
    static class RunnableWorker implements Runnable {
        final Counter counter;
        RunnableWorker(Counter counter) { this.counter = counter; }
        @Override public void run() { for (int i = 0; i < 1000; i++) counter.increment(); }
    }
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        Thread first = new ThreadWorker(counter);
        Thread second = new Thread(new RunnableWorker(counter), "Runnable worker");
        first.setPriority(Thread.MIN_PRIORITY);
        second.setPriority(Thread.MAX_PRIORITY);
        System.out.println("Before: " + first.isAlive() + ", " + second.isAlive());
        first.start(); second.start();
        first.join(); second.join();
        System.out.println("After: " + first.isAlive() + ", " + second.isAlive());
        System.out.println("Final count: " + counter.value);
    }
}
