import java.util.Scanner;

public class CountDigitsProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int workingNumber = Math.abs(number);
        int count = 0;
        if (workingNumber == 0) {
            count = 1;
        } else {
            while (workingNumber != 0) {
                workingNumber /= 10;
                count++;
            }
        }
        System.out.println("Number of digits = " + count);
        input.close();
    }
}
