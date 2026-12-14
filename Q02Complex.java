public class Q02Complex {
    static class Complex {
        static final int FACTORIAL_LIMIT = 12;
        private double real, imaginary;

    Complex(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }
    void display() { System.out.println(real + " + " + imaginary + "i"); }
    Complex add(Complex other) {
        return new Complex(this.real + other.real, this.imaginary + other.imaginary);
    }
    Complex add(double real, double imaginary) {
        return new Complex(this.real + real, this.imaginary + imaginary);
    }
    static void swap(Complex a, Complex b) {
        double tempReal = a.real, tempImaginary = a.imaginary;
        a.real = b.real;
        a.imaginary = b.imaginary;
        b.real = tempReal;
        b.imaginary = tempImaginary;
    }
    static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
        System.out.println("Inside primitive swap: " + a + ", " + b);
    }
    static long factorial(int n) {
        if (n < 0 || n > FACTORIAL_LIMIT) throw new IllegalArgumentException("Use 0..12");
        return n <= 1 ? 1 : n * factorial(n - 1);
    }
    }
    public static void main(String[] args) {
        Complex first = new Complex(1, 2), second = new Complex(3, 4);
        first.add(second).display();
        first.add(5.0, 6.0).display();
        Complex.swap(first, second); // Copies of references point to the same mutable objects.
        System.out.print("Objects after swap: "); first.display(); second.display();
        int x = 10, y = 20;
        Complex.swap(x, y); // Primitive copies change only inside the method.
        System.out.println("Primitives after swap: " + x + ", " + y);
        System.out.println("5! = " + Complex.factorial(5));
    }
}
