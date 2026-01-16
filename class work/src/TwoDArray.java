import java.util.Scanner;

public class TwoDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Rows: "); int rows = sc.nextInt();
        System.out.print("Cols: "); int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];

        // Input
        System.out.println("Enter elements:");
        for(int i=0; i<rows; i++)
            for(int j=0; j<cols; j++)
                arr[i][j] = sc.nextInt();

        // Display
        System.out.println("Original:");
        display(arr);

        // Insert at position (creates new larger array)
        System.out.print("Row to insert (0-"+(rows-1)+"): "); int insRow = sc.nextInt();
        System.out.print("Col to insert (0-"+(cols-1)+"): "); int insCol = sc.nextInt();
        System.out.print("New value: "); int newVal = sc.nextInt();
        arr = insertElement(arr, insRow, insCol, newVal);
        display(arr);

        sc.close();
    }

    static void display(int[][] arr) {
        for(int[] row : arr) {
            for(int val : row)
                System.out.print(val + " ");
            System.out.println();
        }
        System.out.println();
    }

    // Insert by creating new larger array
    static int[][] insertElement(int[][] arr, int row, int col, int value) {
        int[][] newArr = new int[arr.length][arr[0].length + 1];

        for(int i=0; i<arr.length; i++) {
            for(int j=0; j<arr[0].length; j++) {
                if(i == row && j >= col) {
                    if(j == col) newArr[i][j] = value;
                    else newArr[i][j+1] = arr[i][j];
                } else {
                    newArr[i][j] = arr[i][j];
                }
            }
        }
        return newArr;
    }
}
