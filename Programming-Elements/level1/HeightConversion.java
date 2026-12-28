import java.util.Scanner;

// Convert height in centimeters to feet and inches
class HeightConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double centimetersPerInch = 2.54;
        int inchesPerFoot = 12;
        System.out.print("Enter height in centimeters: ");
        double heightCm = input.nextDouble();
        double totalInches = heightCm / centimetersPerInch;
        int feet = (int) (totalInches / inchesPerFoot);
        double remainingInches = totalInches - feet * inchesPerFoot;
        System.out.println("Your Height in cm is " + heightCm + " while in feet is "
                + feet + " and remaining inches are " + remainingInches);
        input.close();
    }
}
