/*
 * TCSS 360: Group Assignment 1 FINAL solution
 */
package OfficialMinesweeper;

import java.util.Scanner;

/**
 * Creates a hinted representation of a minesweeper game based on
 * the mines present in the grid and their surroundings.
 * @author Cuauhtemoc Aguilar Mandujano, RJ Calderon, Jack Chen
 * @version 1
 */
public class OfficialMinesweeperSolution {
    /**
     * Runs the program.
     * @param theArgs
     */
    public static void main(String[] theArgs) {
        Scanner scan = new Scanner(System.in);
        int width;
        int length;
        int fieldNumber = 1;

        do {
            width = scan.nextInt();
            length = scan.nextInt();

            if (width > 0 && length > 0) {
                char[][] matrix = readMineField(width, length, scan);
                printField(matrix, fieldNumber++);
            }
        } while (width > 0 && length > 0);
        scan.close();
    }

    /**
     * reads the given field from System.in and creates a matrix of char with
     * the corresponding characters.
     * @param theWidth the maximum row size for the array
     * @param theLength the maximum column size for the array
     * @param theScanner scanner to read input from
     * @return matrix containing mines and empty spaces
     */
    public static char[][] readMineField(int theWidth, int theLength, Scanner theScanner) {
        char[][] matrix = new char[theWidth][theLength];
        theScanner.nextLine();

        for (int i = 0; i < theWidth; i++) {
            String row = theScanner.nextLine();
            matrix[i] = row.toCharArray();
        }
        return matrix;
    }

    /**
     * prints the field into the console formatted as directed.
     * @param theArray the array being printed
     * @param theFieldNumber the number corresponding to this instance of the array
     */
    public static void printField(char[][] theArray, int theFieldNumber) {
        int row = theArray.length;
        int column = theArray[0].length;
        System.out.println("Field #" + theFieldNumber + ":");
        for (int n = 0; n < row; n++) {
            for (int m = 0; m < column; m++) {
                if (theArray[n][m] =='*'){
                    System.out.print('*');
                } else {
                    System.out.print(countAdjacentMines(theArray, n, m));
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    /**
     * Checks the given location's surroundings for mines within the matrix
     * and calculates the amount of mines around the given point
     * @param theMatrix the 2d char array that contains the given point
     * @param theRow the row location for the point being searched
     * @param theColumn the column location for the point being searched
     * @return mineCount the total amount of mines around the location
     */
    public static int countAdjacentMines(char[][] theMatrix, int theRow, int theColumn) {
        int mineCount = 0;
        int maxRow = theMatrix.length;
        int maxCol = theMatrix[0].length;
        for (int m = -1; m <= 1; m++){
            for (int n = -1; n <= 1; n++){
                int possibleRow = theRow + m;
                int possibleColumn = theColumn + n;
                if (possibleRow >= 0 && possibleRow < maxRow && possibleColumn >= 0 && possibleColumn < maxCol) {
                    if (theMatrix[theRow + m][theColumn + n] == '*') {
                        mineCount++;
                    }
                }
            }
        }
        return mineCount;
    }

}
