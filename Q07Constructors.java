public class Q07Constructors {
    static class A {
        A(int x) { System.out.println("A constructor, x = " + x); }
        void show() { System.out.println("A.show()"); }
    }
    static class B extends A {
        B(int x) {
            super(x); // Without this, Java inserts super(), but A has no no-arg constructor: compile-time error.
            System.out.println("B constructor");
        }
    }
    static class C extends B {
        C(int x) { super(x); System.out.println("C constructor"); }
        @Override void show() { super.show(); System.out.println("C.show()"); }
    }
    public static void main(String[] args) { new C(7).show(); }
}
