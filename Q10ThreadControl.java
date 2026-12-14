public class Q10ThreadControl {
    static class CountingWorker extends Thread {
        CountingWorker(String name) { super(name); }
        @Override public void run() {
            for (int count = 1; count <= 5; count++) {
                System.out.println(getName() + ": " + count);
                try { Thread.sleep(60); }
                catch (InterruptedException e) { interrupt(); return; }
            }
        }
    }
    static class ControlledWorker extends Thread {
        private final Object gate = new Object();
        private volatile boolean paused;
        private volatile boolean stopped;
        ControlledWorker() { super("Controlled worker"); }
        void suspendWork() { paused = true; }
        void resumeWork() { synchronized (gate) { paused = false; gate.notifyAll(); } }
        void stopWork() { synchronized (gate) { stopped = true; paused = false; gate.notifyAll(); } }
        @Override public void run() {
            int count = 0;
            while (!stopped) {
                synchronized (gate) {
                    while (paused && !stopped) {
                        try { gate.wait(); }
                        catch (InterruptedException e) { interrupt(); return; }
                    }
                }
                if (stopped) break;
                System.out.println(getName() + ": " + ++count);
                try { Thread.sleep(40); }
                catch (InterruptedException e) { interrupt(); return; }
            }
        }
    }
    static void states(Thread[] threads, String label) {
        for (Thread thread : threads) System.out.println(label + " " + thread.getName() + ": " + thread.getState());
    }
    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = {new CountingWorker("Low"), new CountingWorker("Normal"), new CountingWorker("High")};
        threads[0].setPriority(Thread.MIN_PRIORITY);
        threads[1].setPriority(Thread.NORM_PRIORITY);
        threads[2].setPriority(Thread.MAX_PRIORITY);
        states(threads, "Before");
        for (Thread thread : threads) thread.start();
        Thread.sleep(20);
        states(threads, "Running"); // RUNNABLE or TIMED_WAITING depends on scheduling.
        for (Thread thread : threads) thread.join();
        states(threads, "After");

        ControlledWorker controlled = new ControlledWorker();
        controlled.start();
        Thread.sleep(100);
        controlled.suspendWork();
        System.out.println("Requested pause");
        Thread.sleep(100);
        controlled.resumeWork();
        System.out.println("Resumed");
        Thread.sleep(100);
        controlled.stopWork();
        controlled.join();
        System.out.println("Stopped safely: " + controlled.getState());
    }
}
