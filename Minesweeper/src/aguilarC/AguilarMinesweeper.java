/*
 * TCSS 360: Group Assignment 1
 */
package aguilarC;



import java.util.Scanner;

/**
 * @author Cuauhtemoc Aguilar Mandujano
 * @version 1
 */
public class AguilarMinesweeper {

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
                char[][] hintedMatrix = createHints(matrix);
                printMatrix(hintedMatrix, fieldNumber++);
            }
        } while (width > 0 && length > 0);
        scan.close();
    }

    private static char[][] readMineField(int theWidth, int theLength, Scanner theScanner) {
        char[][] matrix = new char[theWidth][theLength];
        theScanner.nextLine();

        for (int i = 0; i < theWidth; i++) {
            String row = theScanner.nextLine();
            matrix[i] = row.toCharArray();
        }

        return matrix;
    }

    private static char[][] createHints(char[][] theMatrix) {
        int width = theMatrix.length;
        int length = theMatrix[0].length;
        char[][] result = new char[width][length];


        for (int i = 0; i < width; i++) {
            for (int j = 0; j < length; j++) {
                if (theMatrix[i][j] == '*') {
                    result[i][j] = '*';
                } else { //convert int result to char
                    result[i][j] = (char)(countAdjacentMines(theMatrix, i, j) + '0');
                }
            }
        }

        return result;
    }


    private static int countAdjacentMines(char[][] theMatrix, int theRow, int theColumn) {
        int[] possibleRow = {-1, -1, -1, 0, 1, 1, 1, 0};
        int[] possibleColumn = {-1, 0, 1, 1, 1, 0, -1, -1};
        int count = 0;
        int width = theMatrix.length;
        int length = theMatrix[0].length;

        for (int i = 0; i < possibleRow.length; i++) {
            int checkRow = theRow + possibleRow[i];
            int checkCol = theColumn + possibleColumn[i];

            if (checkRow >= 0 && checkRow < width && checkCol >= 0 && checkCol < length) {
                if (theMatrix[checkRow][checkCol] == '*') {
                    count++;
                }
            }
        }

        return count;
    }

    private static void printMatrix(char[][] matrix, int theFieldNumber) {
        System.out.println("Field #" + theFieldNumber + ":");
        for (char[] row : matrix) {
            for (char c : row) {
                System.out.print(c);
            }
            System.out.println();
        }
        System.out.println();
    }
}
