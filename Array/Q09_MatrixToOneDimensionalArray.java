import java.util.Scanner;

public class Q09_MatrixToOneDimensionalArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int rows = input.nextInt();
        System.out.print("Enter columns: ");
        int columns = input.nextInt();
        if (rows <= 0 || columns <= 0) {
            System.out.println("Invalid dimensions.");
            input.close();
            return;
        }
        int[][] matrix = new int[rows][columns];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print("Enter element [" + i + "][" + j + "]: ");
                matrix[i][j] = input.nextInt();
            }
        }
        int[] array = new int[rows * columns];
        int index = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                array[index++] = matrix[i][j];
            }
        }
        System.out.print("One-dimensional array: ");
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
        input.close();
    }
}
