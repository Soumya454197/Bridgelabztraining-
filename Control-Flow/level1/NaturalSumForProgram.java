import java.util.Scanner;

public class NaturalSumForProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        if (number > 0) {
            long formulaSum = (long) number * (number + 1) / 2;
            long loopSum = 0;
            for (int i = 1; i <= number; i++) {
                loopSum += i;
            }
            System.out.println("Sum using formula = " + formulaSum);
            System.out.println("Sum using for loop = " + loopSum);
            System.out.println("Both results are correct: " + (formulaSum == loopSum));
        } else {
            System.out.println("The number is not a natural number");
        }
        input.close();
    }
}
