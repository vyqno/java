public class Q05Student {
    static class Student {
        static int count = printStaticField();
        static int printStaticField() {
            System.out.println("Static variable initialized");
            return 0;
        }
        static { System.out.println("Static block runs once"); }
        { System.out.println("Instance initializer runs"); }
        Student() {
            count++;
            System.out.println("Constructor runs for student " + count);
        }
        static void showInfo(int number) { System.out.println("Number: " + number); }
        static void showInfo(String name) { System.out.println("Name: " + name); }
        static void showInfo(String name, int age) { System.out.println(name + ", age " + age); }
        void show(int rollNumber) { System.out.println("Roll number: " + rollNumber); }
        void show(String course) { System.out.println("Course: " + course); }
    }
    public static void main(String[] args) {
        Student one = new Student();
        new Student();
        new Student();
        Student.showInfo(3);
        Student.showInfo("Maya");
        Student.showInfo("Maya", 20);
        one.show(101);
        one.show("Java");
        // The static variable initializer and static block run once, in source order.
        // For each new object, the instance initializer runs before its constructor.
        // Overloads are chosen at compile time from the number and types of arguments.
    }
}
