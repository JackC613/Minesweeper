package CalderonR;/*
RJ Calderon
TCSS 360 A
Individual Solution for Assignment 1
 */
/*
RJ Calderon
TCSS 360
Autumn 2024

Assignment 1
 */
import java.util.Scanner;


public class CalderonMinesweeper {

    // represents row and column/size of minesweeper array
    static int row;
    static int column;
    static char[][] newArray;
    static int fieldCount;

    // represents buffer zone
    // adding buffer to row and column allows array to
    // search in a 8x8 grid around a given point
    // without running into IndexOutOfBound exceptions
    // i.e:
    /*  # # #      X X X X X    0 = Selected Point
        * 0 *      X * * * X    X = Buffer Zone
        * * *  --> X * * * X    # = ArrayIndexOutOfBound errors
        * * *      X * * * X
                   X X X X X
        3 x 3       5 x 5
     */
    static final int BUFFER = 2;


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        fieldCount = 1;
        do {
            row = scanner.nextInt();
            column = scanner.nextInt();
            if (row > 0 & column > 0) {
                System.out.println("Field #" + fieldCount + ":");
                msArrayReader(scanner);
                System.out.println();
            }
        }
        while (row != 0 & column != 0);
    }


    public static void msArrayReader(Scanner scanner) {
        // n and m represent rows and columns respectively
        newArray = new char[row + BUFFER][column + BUFFER];
        for (int m = 0; m < row; m++) {
            String line = scanner.next();
            for (int n = 0; n < column; n++) {
                newArray[m + 1][n + 1] = line.charAt(n);
            }
        }
        msArrayPrinter(newArray);
        fieldCount++;
    }

    private static void msArrayPrinter(char[][] newArray){
        for (int n = 1; n <= row; n++) {
            for (int m = 1; m <= column; m++) {
                if (newArray[n][m] =='*'){
                    System.out.print('*');
                } else {
                    System.out.print(countCloseMines(newArray, n, m));
                }
            }
            System.out.println();
        }
    }

    private static int countCloseMines(char[][] newArray, int row, int column){
        int mineCount = 0;
        for (int m = -1; m <= 1; m++){
            for (int n = -1; n <= 1; n++){
                if (newArray[row + m][column + n] == '*'){
                    mineCount += 1;
                }
            }
        }
        return mineCount;
    }

}