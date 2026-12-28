import java.util.Scanner;

// Calculate total journey distance and time using user inputs
class TravelComputationInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter traveller name: ");
        String name = input.nextLine();
        System.out.print("Enter starting city: ");
        String fromCity = input.nextLine();
        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();
        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();
        System.out.print("Enter distance from starting city to via city (miles): ");
        double distanceFromToVia = input.nextDouble();
        System.out.print("Enter distance from via city to destination (miles): ");
        double distanceViaToFinalCity = input.nextDouble();
        System.out.print("Enter hours for first part: ");
        int firstHours = input.nextInt();
        System.out.print("Enter minutes for first part: ");
        int firstMinutes = input.nextInt();
        System.out.print("Enter hours for second part: ");
        int secondHours = input.nextInt();
        System.out.print("Enter minutes for second part: ");
        int secondMinutes = input.nextInt();
        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int totalTimeMinutes = (firstHours * 60 + firstMinutes) + (secondHours * 60 + secondMinutes);
        int totalHours = totalTimeMinutes / 60;
        int remainingMinutes = totalTimeMinutes % 60;
        System.out.println("The total distance travelled by " + name + " from " + fromCity
                + " to " + toCity + " via " + viaCity + " is " + totalDistance
                + " miles and total time is " + totalHours + " hours and "
                + remainingMinutes + " minutes.");
        input.close();
    }
}
