import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionThrows {
    public static void main (String[] args) {
        try { 
            integerOfDisplay();
        }
        catch (InputMismatchException e) {
            System.err.println("Oops! An integer please!");
        }
        finally {
            System.out.println("3/2/2026 Program.");
        }
    }

    public static void integerOfDisplay() throws InputMismatchException
    {
        int number;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter an Integer: ");
        number = scanner.nextInt();
        System.out.println("You entered: " + number);

        scanner.close();
    }
}
