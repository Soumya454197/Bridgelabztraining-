import java.util.Scanner;

public class MultiplesBelowOneHundredForProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        if (number > 0 && number < 100) {
            for (int multiple = number; multiple < 100; multiple += number) {
                System.out.println(multiple);
            }
        } else {
            System.out.println("Enter a positive integer less than 100");
        }
        input.close();
    }
}
