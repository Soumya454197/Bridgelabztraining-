import java.util.Scanner;

public class GreatestProperFactorForProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int greatestFactor = 1;
        if (number > 1) {
            for (int i = number - 1; i >= 1; i--) {
                if (number % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }
            System.out.println("Greatest factor = " + greatestFactor);
        } else {
            System.out.println("Enter an integer greater than 1");
        }
        input.close();
    }
}
