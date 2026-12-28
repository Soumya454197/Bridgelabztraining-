import java.util.Scanner;

public class Q04_ArrayValuesAndSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] values = new double[10];
        int index = 0;
        while (index < values.length) {
            System.out.print("Enter a positive number or 0/negative to stop: ");
            double number = input.nextDouble();
            if (number <= 0) {
                break;
            }
            values[index] = number;
            index++;
        }
        double total = 0.0;
        System.out.println("Entered numbers:");
        for (int i = 0; i < index; i++) {
            System.out.println(values[i]);
            total += values[i];
        }
        System.out.println("Total: " + total);
        input.close();
    }
}
