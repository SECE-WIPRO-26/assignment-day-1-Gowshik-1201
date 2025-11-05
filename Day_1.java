import java.util.Scanner;

public class Day_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println(" positive, negative or zero");
        System.out.print("Enter a number: ");
        int n1 = scanner.nextInt();
        if (n1 > 0) {
            System.out.println("Positive");
        } else if (n1 < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }

        System.out.println("\ngreater of two numbers");
        System.out.print("first number: ");
        int a = scanner.nextInt();
        System.out.print("second number: ");
        int b = scanner.nextInt();
        System.out.println("Greater is: " + (a > b ? a : b));

        System.out.println("\n even or odd");
        System.out.print("Enter a number: ");
        int n2 = scanner.nextInt();
        System.out.println(n2 % 2 == 0 ? "EVEN" : "ODD");

        System.out.println("\nsum is even or odd");
        System.out.print("first number: ");
        int x = scanner.nextInt();
        System.out.print("second number: ");
        int y = scanner.nextInt();
        System.out.println("Sum is " + ((x + y) % 2 == 0 ? "EVEN" : "ODD"));

        System.out.println("\n Print numbers from 1 to 100");
        for(int i = 1; i <= 100; i++) {
            System.out.print(i + " ");
        }

        System.out.println("\n alternate numbers");
        for(int i = 1; i <= 99; i += 2) {
            System.out.print(i + " ");
        }

        System.out.println("\n Print alternate numbers ");
        for(int i = 0; i <= 100; i += 2) {
            System.out.print(i + " ");
        }

        System.out.println("\n Print numbers backwards from 100 to 0");
        for(int i = 100; i >= 0; i--) {
            System.out.print(i + " ");
        }

        System.out.println("\n Print numbers backwards");
        for(int i = 100; i >= 1; i -= 3) {
            System.out.print(i + " ");
        }

        scanner.close();
    }
}
