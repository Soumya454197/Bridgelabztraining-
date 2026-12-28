import java.util.Scanner;

public class HarshadNumberProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int workingNumber = Math.abs(number);
        int sum = 0;
        while (workingNumber != 0) {
            int digit = workingNumber % 10;
            sum += digit;
            workingNumber /= 10;
        }
        if (number > 0 && sum != 0 && number % sum == 0) {
            System.out.println(number + " is a Harshad Number");
        } else {
            System.out.println(number + " is not a Harshad Number");
        }
        input.close();
    }
}
