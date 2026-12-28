import java.util.Scanner;

public class ArmstrongNumberProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int originalNumber = number;
        int sum = 0;
        int workingNumber = Math.abs(number);
        while (workingNumber != 0) {
            int digit = workingNumber % 10;
            sum += digit * digit * digit;
            workingNumber /= 10;
        }
        if (number >= 0 && sum == originalNumber) {
            System.out.println(number + " is an Armstrong Number");
        } else {
            System.out.println(number + " is not an Armstrong Number");
        }
        input.close();
    }
}
