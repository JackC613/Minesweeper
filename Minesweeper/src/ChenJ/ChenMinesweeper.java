package ChenJ; /**
 * TCSS 360: Group Assignment 1
 */

import java.time.Duration;
import java.time.Instant;
import java.util.Scanner;

/**
 * @author Jack Chen
 * 
 */
public class ChenMinesweeper {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int fieldNumber = 0;

        while (true) {
            
            int n = scanner.nextInt();
            int m = scanner.nextInt();
            if (n == 0 && m == 0) {
                break;
            }

            fieldNumber++;
            char[][] field = new char[n][m];
            scanner.nextLine(); 

            
            for (int i = 0; i < n; i++) {
                String line = scanner.nextLine();
                field[i] = line.toCharArray();
            }

            
            int[][] hints = new int[n][m];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if (field[i][j] == '*') {
                        for (int x = -1; x <= 1; x++) {
                            for (int y = -1; y <= 1; y++) {
                                int newRow = i + x;
                                int newCol = j + y;
                                if (newRow >= 0 && newRow < n && newCol >= 0 && newCol < m && field[newRow][newCol] != '*') {
                                    hints[newRow][newCol]++;
                                }
                            }
                        }
                    }
                }
            }

            
            System.out.println("Field #" + fieldNumber + ":");
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if (field[i][j] == '*') {
                        System.out.print('*');
                    } else {
                        System.out.print(hints[i][j]);
                    }
                }
                System.out.println();
            }
            System.out.println();
        }

        scanner.close();
    }
}
