import java.util.Scanner;

public class PowerForProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int power = input.nextInt();
        if (number >= 0 && power >= 0) {
            long result = 1;
            for (int i = 1; i <= power; i++) {
                result *= number;
            }
            System.out.println("Result = " + result);
        } else {
            System.out.println("Enter non-negative integers");
        }
        input.close();
    }
}
