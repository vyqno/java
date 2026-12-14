public class Q12TrafficLight {
    enum TrafficLight {
        RED(1), GREEN(1), YELLOW(1);
        final int seconds;
        TrafficLight(int seconds) { this.seconds = seconds; }
        TrafficLight next() {
            switch (this) {
                case RED: return GREEN;
                case GREEN: return YELLOW;
                default: return RED;
            }
        }
    }
    public static void main(String[] args) throws InterruptedException {
        for (TrafficLight light : TrafficLight.values())
            System.out.println("values(): " + light + ", ordinal(): " + light.ordinal());
        System.out.println("valueOf(): " + TrafficLight.valueOf("RED"));
        Thread signal = new Thread(() -> {
            TrafficLight light = TrafficLight.RED;
            for (int change = 1; change <= 10; change++) {
                System.out.println("Change " + change + ": " + light + " (" + light.seconds + " s)");
                try { Thread.sleep(light.seconds * 1000L); }
                catch (InterruptedException e) { Thread.currentThread().interrupt(); return; }
                light = light.next();
            }
        }, "Traffic signal");
        signal.start(); signal.join();
    }
}
