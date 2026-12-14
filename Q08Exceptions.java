import java.util.Scanner;

public class Q08Exceptions {
    static class InvalidAgeException extends Exception {
        InvalidAgeException(String message) { super(message); }
    }
    static class InvalidEmailException extends RuntimeException {
        InvalidEmailException(String message) { super(message); }
    }
    static class ServiceException extends Exception {
        ServiceException(String message, Throwable cause) { super(message, cause); }
    }
    static void validate(String name, int age, String email) throws InvalidAgeException {
        if (age < 18 || age > 60) throw new InvalidAgeException("Age must be between 18 and 60");
        int at = email.indexOf('@');
        if (at < 1 || email.indexOf('.', at + 2) < 0 || email.endsWith("."))
            throw new InvalidEmailException("Email must have '@' and a later '.'");
        System.out.println("Valid user: " + name);
    }
    static void lowLevel() { int zero = 0; System.out.println(10 / zero); }
    static void service() throws ServiceException {
        try { lowLevel(); }
        catch (ArithmeticException cause) { throw new ServiceException("Service failed", cause); }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Name: "); String name = scanner.nextLine();
        System.out.print("Age: ");
        int age;
        try { age = Integer.parseInt(scanner.nextLine().trim()); }
        catch (NumberFormatException e) { System.out.println("Age must be an integer"); return; }
        System.out.print("Email: "); String email = scanner.nextLine();
        try { validate(name, age, email); }
        catch (InvalidAgeException | InvalidEmailException e) { System.out.println(e); }
        try { service(); }
        catch (ServiceException e) { System.out.println("Original cause: " + e.getCause()); }
    }
}
