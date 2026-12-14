public class Q04AnimalDog {
    static class Animal {
        String name = "Animal";
        void sound() { System.out.println("Animal makes a sound"); }
    }
    static class Dog extends Animal {
        String name = "Dog";
        @Override void sound() { System.out.println("Dog barks"); }
    }
    public static void main(String[] args) {
        Animal a = new Dog();
        System.out.println(a.name);
        a.sound();
        System.out.println(((Dog) a).name);
    }
}
