public class Q06Overloading {
    static void show(long a, long b) { System.out.println("long version"); }
    static void show(double a, double b) { System.out.println("double version"); }
    static void show(char a, char b) { System.out.println("char version"); }
    public static void main(String[] args) {
        show(5, 5);
        show(5, 5.5);
        show('A', 'B');
        show('A', 5);
    }
}
