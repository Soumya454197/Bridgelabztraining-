import java.util.Scanner;

// Convert weight in pounds to kilograms
class PoundsToKilograms {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double kilogramsPerPound = 2.2;
        System.out.print("Enter weight in pounds: ");
        double weightPounds = input.nextDouble();
        double weightKilograms = weightPounds * kilogramsPerPound;
        System.out.println("The weight of the person in pound is " + weightPounds
                + " and in kg is " + weightKilograms);
        input.close();
    }
}
