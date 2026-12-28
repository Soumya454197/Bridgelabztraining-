import java.util.Scanner;

public class NaturalSumWhileProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        if (number > 0) {
            long formulaSum = (long) number * (number + 1) / 2;
            long loopSum = 0;
            int counter = 1;
            while (counter <= number) {
                loopSum += counter;
                counter++;
            }
            System.out.println("Sum using formula = " + formulaSum);
            System.out.println("Sum using while loop = " + loopSum);
            System.out.println("Both results are correct: " + (formulaSum == loopSum));
        } else {
            System.out.println("The number is not a natural number");
        }
        input.close();
    }
}
