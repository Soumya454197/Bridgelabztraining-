import java.util.Scanner;

// Calculate rounds needed to complete a 5 km run
class TriangularParkRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double targetDistanceMeters = 5000;
        System.out.print("Enter first side in meters: ");
        double side1 = input.nextDouble();
        System.out.print("Enter second side in meters: ");
        double side2 = input.nextDouble();
        System.out.print("Enter third side in meters: ");
        double side3 = input.nextDouble();
        double perimeter = side1 + side2 + side3;
        double rounds = Math.ceil(targetDistanceMeters / perimeter);
        System.out.println("The total number of complete rounds needed is " + (int) rounds
                + " to complete 5 km.");
        input.close();
    }
}
