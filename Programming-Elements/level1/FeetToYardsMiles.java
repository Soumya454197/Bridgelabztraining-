import java.util.Scanner;

// Convert feet into yards and miles
class FeetToYardsMiles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double feetPerYard = 3;
        double yardsPerMile = 1760;
        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();
        double distanceInYards = distanceInFeet / feetPerYard;
        double distanceInMiles = distanceInYards / yardsPerMile;
        System.out.println("The distance is " + distanceInYards + " yards and "
                + distanceInMiles + " miles");
        input.close();
    }
}
