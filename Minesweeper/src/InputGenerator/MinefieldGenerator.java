package InputGenerator;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class MinefieldGenerator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        boolean generateAnother = true;

        while (generateAnother) {
            // Get user input
            System.out.print("Enter the number of rows: ");
            int rows = scanner.nextInt();

            System.out.print("Enter the number of columns: ");
            int cols = scanner.nextInt();

            System.out.print("Enter the percentage of mines (0-100): ");
            int minePercentage = scanner.nextInt();

            // Validate percentage
            if (minePercentage < 0 || minePercentage > 100) {
                System.out.println("Invalid percentage. Please enter a value between 0 and 100.");
                continue;
            }

            // Calculate the number of mines based on the percentage
            int totalCells = rows * cols;
            int totalMines = (int) Math.round(totalCells * (minePercentage / 100.0));

            // Create minefield
            char[][] minefield = generateMinefield(rows, cols, totalMines, random);

            // Write minefield to file
            try (FileWriter writer = new FileWriter("teamMinefield.txt", true)) {
                writer.write(rows + " " + cols + "\n");
                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        writer.write(minefield[i][j]);
                    }
                    writer.write("\n");
                }
                writer.write("\n");
                System.out.println("Minefield generated and written to teamMinefield.txt");
            } catch (IOException e) {
                System.out.println("Error writing to file: " + e.getMessage());
            }

            // Ask if user wants to generate another minefield
            System.out.print("Do you want to enter data for another minefield? (yes/no): ");
            String response = scanner.next().trim().toLowerCase();
            generateAnother = response.equals("yes");
        }


        scanner.close();
        System.out.println("Program terminated.");
    }

    // Function to generate the minefield
    private static char[][] generateMinefield(int rows, int cols, int totalMines, Random random) {
        char[][] minefield = new char[rows][cols];

        // Initialize the field with safe spots
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                minefield[i][j] = '.';
            }
        }

        // Place mines randomly
        int minesPlaced = 0;
        while (minesPlaced < totalMines) {
            int randRow = random.nextInt(rows);
            int randCol = random.nextInt(cols);
            if (minefield[randRow][randCol] == '.') {
                minefield[randRow][randCol] = '*';
                minesPlaced++;
            }
        }

        return minefield;
    }
}
