/*
 * TCSS 360 Assignment 1 solution tests
 */
package OfficialMinesweeper;
import org.junit.Before;
import org.junit.Test;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

import static org.junit.Assert.assertEquals;

/**
 * @author Cuauhtemoc Aguilar Mandujano, RJ Calderon, Jack Chen
 * @version 1
 */
public class OfficialMinesweeperTest {
    /** File containing 1x1 matrix with a singular mine */
    private static final File oneMine = new File("src/oneMineInput.txt");
    /** File containing 1x1 matrix with no mines */
    private static final File oneDot = new File("src/oneDotInput.txt");
    /** File containing 3x3 matrix with a mine in the middle */
    private static final File surroundedMine = new File("src/surroundedMineInput.txt");
    /** File containing 3x3 matrix with mines in a diagonal line */
    private static final File diagonalMine = new File("src/diagonalMineInput.txt");
    /** File containing 3x3 matrix with all mines except the middle */
    private static final File allMinesEmptyMiddle = new File("src/allMinesEmptyMiddleInput.txt");
    /** File containing 100x100 matrix with no mines */
    private static final File maxNoMines = new File("src/maxNoMinesInput.txt");
    /** File containing 100x100 matrix with all mines */
    private static final File maxAllMines = new File("src/maxAllMinesInput.txt");
    /** int containing the field number of the field, always 1 for testing purposes */
    private static final int fieldNumber = 1;

    /**
     * Tests if the minefield was read correctly in a 1x1 field with one mine
     * @throws FileNotFoundException if no file found in directory.
     */
    @Test
    public void array1x1TestOneMineRead() throws FileNotFoundException {
        Scanner scan = new Scanner(oneMine);
        int row = scan.nextInt();
        int column = scan.nextInt();
        char[][] field = OfficialMinesweeperSolution.readMineField(row, column, scan);
        assertEquals('*', field[0][0]);
    }

    /**
     * Tests if the minefield was read correctly in a 1x1 field with no mines
     * @throws FileNotFoundException if no file found in directory
     */
    @Test
    public void array1x1TestOneDotRead() throws FileNotFoundException {
        Scanner scan = new Scanner(oneDot);
        int row = scan.nextInt();
        int column = scan.nextInt();
        char[][] field = OfficialMinesweeperSolution.readMineField(row, column, scan);
        assertEquals('.', field[0][0]);
    }

    /**
     * tests if the minefield was read correctly in a 3x3 field.
     * contains only one mine in the middle
     * @throws FileNotFoundException if no file found in directory
     */
    @Test
    public void array3x3TestSurroundedMineRead() throws FileNotFoundException {
        Scanner scan = new Scanner(surroundedMine);
        char[][] expected = {
                {'.', '.', '.'},
                {'.', '*', '.'},
                {'.', '.', '.'}
        };
        int row = scan.nextInt();
        int column = scan.nextInt();
        char[][] field = OfficialMinesweeperSolution.readMineField(row, column, scan);
        for (int i = 0; i < 3; i++){
            for(int j = 0; i < 3; i++){
                assertEquals(expected[i][j], field[i][j]);
            }
        }
    }

    /**
     * Test if the minefield was read correctly in a 3x3 field.
     * contains mines in a diagonal line
     * @throws FileNotFoundException if no file is found in directory
     */
    @Test
    public void array3x3TestDiagonalMineRead() throws FileNotFoundException {
        Scanner scan = new Scanner(diagonalMine);
        char[][] expected = {
                {'*', '.', '.'},
                {'.', '*', '.'},
                {'.', '.', '*'}
        };
        int row = scan.nextInt();
        int column = scan.nextInt();
        char[][] field = OfficialMinesweeperSolution.readMineField(row, column, scan);
        for (int i = 0; i < 3; i++){
            for(int j = 0; i < 3; i++){
                assertEquals(expected[i][j], field[i][j]);
            }
        }
    }

    /**
     * Tests if the minefield was read correctly in a 3x3 field.
     * field contains all mines except middle
     * @throws FileNotFoundException if no file is found in directory
     */
    @Test
    public void array3x3TestAllMinesEmptyMiddleRead() throws FileNotFoundException {
        Scanner scan = new Scanner(allMinesEmptyMiddle);
        char[][] expected = {
                {'*', '*', '*'},
                {'*', '.', '*'},
                {'*', '*', '*'}
        };
        int row = scan.nextInt();
        int column = scan.nextInt();
        char[][] field = OfficialMinesweeperSolution.readMineField(row, column, scan);
        for (int i = 0; i < 3; i++){
            for(int j = 0; i < 3; i++){
                assertEquals(expected[i][j], field[i][j]);
            }
        }
    }

    /**
     * Tests if a 100x100 minefield was read correctly.
     * contains all mines.
     * @throws FileNotFoundException if no file is found in directory
     */
    @Test
    public void array100x100AllMinesRead() throws FileNotFoundException {
        Scanner scan = new Scanner(maxAllMines);

        int row = scan.nextInt();
        int column = scan.nextInt();
        char[][] field = OfficialMinesweeperSolution.readMineField(row, column, scan);
        for (int i = 0; i < 3; i++){
            for(int j = 0; i < 3; i++){
                assertEquals('*', field[i][j]);
            }
        }
    }

    /**
     * Tests if a 100x100 minefield was read correctly.
     * contains no mines.
     * @throws FileNotFoundException if no file is found in directory
     */
    @Test
    public void array100x100NoMinesRead() throws FileNotFoundException {
        Scanner scan = new Scanner(maxNoMines);

        int row = scan.nextInt();
        int column = scan.nextInt();
        char[][] field = OfficialMinesweeperSolution.readMineField(row, column, scan);
        for (int i = 0; i < 3; i++){
            for(int j = 0; i < 3; i++){
                assertEquals('.', field[i][j]);
            }
        }
    }

    /**
     * grabs output from system.in and puts it into a file then compare with desired result.
     * creates minefield from file and prints out to console, which is grabbed by printstream
     * and put into a file for comparison
     * @throws IOException if file not found in directory
     */
    @Test
    public void test1x1OneMineOutput() throws IOException {
        Scanner scan = new Scanner(oneMine);
        PrintStream ps = null;
        try{
            FileOutputStream fileOut = new FileOutputStream("src/1x1MineHintedResult.txt");
            ps = new PrintStream(fileOut);
            System.setOut(ps);
        } catch (Exception e){
            e.printStackTrace();
        }
        //create field
        int row = scan.nextInt();
        int column = scan.nextInt();
        char[][] field = OfficialMinesweeperSolution.readMineField(row, column, scan);
        OfficialMinesweeperSolution.printField(field, fieldNumber);
        if(ps != null) {
            ps.close();
        }

        //compare 1x1MineHintedResult.txt with oneMineSolution.txt
        assertEquals(-1L, Files.mismatch(Path.of("src/1x1MineHintedResult.txt"),
                Path.of("src/oneMineSolution.txt")));
    }

    /**
     * grabs output from system.in and puts it into a file then compare with desired result.
     * creates minefield from file and prints out to console, which is grabbed by printstream
     * and put into a file for comparison
     * @throws IOException if file not found in directory
     */
    @Test
    public void test1x1OneDotOutput() throws IOException {
        Scanner scan = new Scanner(oneDot);
        PrintStream ps = null;
        try{
            FileOutputStream fileOut = new FileOutputStream("src/1x1DotHintedResult.txt");
            ps = new PrintStream(fileOut);
            System.setOut(ps);
        } catch (Exception e){
            e.printStackTrace();
        }
        //create field
        int row = scan.nextInt();
        int column = scan.nextInt();
        char[][] field = OfficialMinesweeperSolution.readMineField(row, column, scan);
        OfficialMinesweeperSolution.printField(field, fieldNumber);
        if(ps != null) {
            ps.close();
        }

        //compare 1x1MineHintedResult.txt with oneMineSolution.txt
        assertEquals(-1L, Files.mismatch(Path.of("src/1x1DotHintedResult.txt"),
                Path.of("src/oneDotSolution.txt")));
    }

    /**
     * grabs output from system.in and puts it into a file then compare with desired result.
     * creates minefield from file and prints out to console, which is grabbed by printstream
     * and put into a file for comparison
     * @throws IOException if file not found in directory
     */
    @Test
    public void surroundedMineOutput() throws IOException {
        Scanner scan = new Scanner(surroundedMine);
        PrintStream ps = null;
        try{
            FileOutputStream fileOut = new FileOutputStream("src/surroundedMineResult.txt");
            ps = new PrintStream(fileOut);
            System.setOut(ps);
        } catch (Exception e){
            e.printStackTrace();
        }
        //create field
        int row = scan.nextInt();
        int column = scan.nextInt();
        char[][] field = OfficialMinesweeperSolution.readMineField(row, column, scan);
        OfficialMinesweeperSolution.printField(field, fieldNumber);
        if(ps != null) {
            ps.close();
        }

        //compare 1x1MineHintedResult.txt with oneMineSolution.txt
        assertEquals(-1L, Files.mismatch(Path.of("src/surroundedMineResult.txt"),
                Path.of("src/surroundedMineSolution.txt")));
    }

    /**
     * grabs output from system.in and puts it into a file then compare with desired result.
     * creates minefield from file and prints out to console, which is grabbed by printstream
     * and put into a file for comparison
     * @throws IOException if file not found in directory
     */
    @Test
    public void DiagonalMineOutput() throws IOException {
        Scanner scan = new Scanner(diagonalMine);
        PrintStream ps = null;
        try{
            FileOutputStream fileOut = new FileOutputStream("src/DiagonalMineResult.txt");
            ps = new PrintStream(fileOut);
            System.setOut(ps);
        } catch (Exception e){
            e.printStackTrace();
        }
        //create field
        int row = scan.nextInt();
        int column = scan.nextInt();
        char[][] field = OfficialMinesweeperSolution.readMineField(row, column, scan);
        OfficialMinesweeperSolution.printField(field, fieldNumber);
        if(ps != null) {
            ps.close();
        }

        //compare 1x1MineHintedResult.txt with oneMineSolution.txt
        assertEquals(-1L, Files.mismatch(Path.of("src/DiagonalMineResult.txt"),
                Path.of("src/DiagonalMineSolution.txt")));
    }

    /**
     * grabs output from system.in and puts it into a file then compare with desired result.
     * creates minefield from file and prints out to console, which is grabbed by printstream
     * and put into a file for comparison
     * @throws IOException if file not found in directory
     */
    @Test
    public void allMinesEmptyMiddleOutput() throws IOException {
        Scanner scan = new Scanner(allMinesEmptyMiddle);
        PrintStream ps = null;
        try{
            FileOutputStream fileOut = new FileOutputStream("src/allMinesEmptyMiddleResult.txt");
            ps = new PrintStream(fileOut);
            System.setOut(ps);
        } catch (Exception e){
            e.printStackTrace();
        }
        //create field
        int row = scan.nextInt();
        int column = scan.nextInt();
        char[][] field = OfficialMinesweeperSolution.readMineField(row, column, scan);
        OfficialMinesweeperSolution.printField(field, fieldNumber);
        if(ps != null) {
            ps.close();
        }

        //compare 1x1MineHintedResult.txt with oneMineSolution.txt
        assertEquals(-1L, Files.mismatch(Path.of("src/allMinesEmptyMiddleResult.txt"),
                Path.of("src/allMinesEmptyMiddleSolution.txt")));
    }

    /**
     * grabs output from system.in and puts it into a file then compare with desired result.
     * creates minefield from file and prints out to console, which is grabbed by printstream
     * and put into a file for comparison
     * @throws IOException if file not found in directory
     */
    @Test
    public void maxAllMinesOutput() throws IOException {
        Scanner scan = new Scanner(maxAllMines);
        PrintStream ps = null;
        try{
            FileOutputStream fileOut = new FileOutputStream("src/maxAllMinesResult.txt");
            ps = new PrintStream(fileOut);
            System.setOut(ps);
        } catch (Exception e){
            e.printStackTrace();
        }
        //create field
        int row = scan.nextInt();
        int column = scan.nextInt();
        char[][] field = OfficialMinesweeperSolution.readMineField(row, column, scan);
        OfficialMinesweeperSolution.printField(field, fieldNumber);
        if(ps != null) {
            ps.close();
        }

        //compare 1x1MineHintedResult.txt with oneMineSolution.txt
        assertEquals(-1L, Files.mismatch(Path.of("src/maxAllMinesResult.txt"),
                Path.of("src/maxAllMinesSolution.txt")));
    }

    /**
     * grabs output from system.in and puts it into a file then compare with desired result.
     * creates minefield from file and prints out to console, which is grabbed by printstream
     * and put into a file for comparison
     * @throws IOException if file not found in directory
     */
    @Test
    public void maxNoMinesOutput() throws IOException {
        Scanner scan = new Scanner(maxNoMines);
        PrintStream ps = null;
        try{
            FileOutputStream fileOut = new FileOutputStream("src/maxNoMinesResult.txt");
            ps = new PrintStream(fileOut);
            System.setOut(ps);
        } catch (Exception e){
            e.printStackTrace();
        }
        //create field
        int row = scan.nextInt();
        int column = scan.nextInt();
        char[][] field = OfficialMinesweeperSolution.readMineField(row, column, scan);
        OfficialMinesweeperSolution.printField(field, fieldNumber);
        if(ps != null) {
            ps.close();
        }

        //compare 1x1MineHintedResult.txt with oneMineSolution.txt
        assertEquals(-1L, Files.mismatch(Path.of("src/maxNoMinesResult.txt"),
                Path.of("src/maxNoMinesSolution.txt")));
    }
}
