import java.util.Scanner;

public class OddEvenRangeProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        if (number > 0) {
            for (int i = 1; i <= number; i++) {
                System.out.println(i + (i % 2 == 0 ? " is even" : " is odd"));
            }
        } else {
            System.out.println("Please enter a natural number");
        }
        input.close();
    }
}
