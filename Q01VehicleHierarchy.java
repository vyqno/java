public class Q01VehicleHierarchy {
    interface Chargeable { void charge(); }

    static class Vehicle {
        String brand;
        Vehicle(String brand) {
            this.brand = brand;
            System.out.println("Vehicle constructor");
        }
        void display() { System.out.println("Brand: " + brand); }
    }

    static class Car extends Vehicle {
        String model;
        Car(String brand, String model) {
            super(brand);
            this.model = model;
            System.out.println("Car constructor");
        }
        @Override void display() {
            super.display();
            System.out.println("Model: " + model);
        }
    }

    static class ElectricCar extends Car implements Chargeable {
        int batteryPercent;
        ElectricCar(String brand, String model, int batteryPercent) {
            super(brand, model);
            this.batteryPercent = batteryPercent;
            System.out.println("ElectricCar constructor");
        }
        @Override void display() {
            super.display();
            System.out.println("Battery: " + batteryPercent + "%");
        }
        @Override public void charge() { System.out.println("Charging the electric car"); }
    }

    public static void main(String[] args) {
        ElectricCar car = new ElectricCar("Tata", "Nexon EV", 80);
        Vehicle vehicle = car;
        Chargeable chargeable = car;
        vehicle.display(); // Runtime dispatch calls ElectricCar.display().
        chargeable.charge();
    }
}
