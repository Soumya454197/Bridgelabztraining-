import java.util.Scanner;

public class YoungestTallestFriendsProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int amarAge = input.nextInt();
        double amarHeight = input.nextDouble();
        int akbarAge = input.nextInt();
        double akbarHeight = input.nextDouble();
        int anthonyAge = input.nextInt();
        double anthonyHeight = input.nextDouble();
        String youngest = "Amar";
        int youngestAge = amarAge;
        if (akbarAge < youngestAge) {
            youngest = "Akbar";
            youngestAge = akbarAge;
        }
        if (anthonyAge < youngestAge) {
            youngest = "Anthony";
        }
        String tallest = "Amar";
        double tallestHeight = amarHeight;
        if (akbarHeight > tallestHeight) {
            tallest = "Akbar";
            tallestHeight = akbarHeight;
        }
        if (anthonyHeight > tallestHeight) {
            tallest = "Anthony";
            tallestHeight = anthonyHeight;
        }
        System.out.println("Youngest friend: " + youngest);
        System.out.println("Tallest friend: " + tallest);
        input.close();
    }
}
