import java.util.Scanner;

public class GreatestProperFactorWhileProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int greatestFactor = 1;
        if (number > 1) {
            int counter = number - 1;
            while (counter >= 1) {
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }
                counter--;
            }
            System.out.println("Greatest factor = " + greatestFactor);
        } else {
            System.out.println("Enter an integer greater than 1");
        }
        input.close();
    }
}
