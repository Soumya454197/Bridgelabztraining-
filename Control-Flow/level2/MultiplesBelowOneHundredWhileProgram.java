import java.util.Scanner;

public class MultiplesBelowOneHundredWhileProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        if (number > 0 && number < 100) {
            int multiple = number;
            while (multiple < 100) {
                System.out.println(multiple);
                multiple += number;
            }
        } else {
            System.out.println("Enter a positive integer less than 100");
        }
        input.close();
    }
}
