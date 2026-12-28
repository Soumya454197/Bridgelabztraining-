// Convert kilometers to miles (1 mile = 1.6 km)
class KilometersToMilesFixed {
    public static void main(String[] args) {
        double kilometers = 10.8;
        double kilometersPerMile = 1.6;
        double miles = kilometers / kilometersPerMile;
        System.out.println("The distance " + kilometers + " km in miles is " + miles);
    }
}
