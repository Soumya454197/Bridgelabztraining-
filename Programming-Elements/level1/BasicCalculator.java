import java.util.Scanner;

// Perform basic arithmetic operations
class BasicCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double number1 = input.nextDouble();
        System.out.print("Enter second number: ");
        double number2 = input.nextDouble();
        double addition = number1 + number2;
        double subtraction = number1 - number2;
        double multiplication = number1 * number2;
        System.out.println("Addition, subtraction, multiplication and division of "
                + number1 + " and " + number2 + " are " + addition + ", " + subtraction
                + ", " + multiplication + ", and "
                + (number2 != 0 ? number1 / number2 : "undefined (division by zero)"));
        input.close();
    }
}
