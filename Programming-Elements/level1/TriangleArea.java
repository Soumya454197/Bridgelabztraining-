import java.util.Scanner;

// Calculate triangle area in square centimeters and square inches
class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double centimetersPerInch = 2.54;
        System.out.print("Enter base in centimeters: ");
        double baseCm = input.nextDouble();
        System.out.print("Enter height in centimeters: ");
        double heightCm = input.nextDouble();
        double areaSquareCm = 0.5 * baseCm * heightCm;
        double areaSquareInches = areaSquareCm / (centimetersPerInch * centimetersPerInch);
        System.out.println("Triangle area is " + areaSquareCm + " square centimeters and "
                + areaSquareInches + " square inches");
        input.close();
    }
}
