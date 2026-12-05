
import java.util.Scanner;
import java.util.Random;

public class Main {

    public static String[][] createBoard() {

        String[][] board = {
                {" ", " ", " "},
                {" ", " ", " "},
                {" ", " ", " "}
        };

        return board;
    }

    public static void displayBoard(String[][] board) {

        System.out.println();
        System.out.println("             XO GAME");
        System.out.println();

        System.out.println("    +-------+-------+-------+");

        for (int i = 0; i < 3; i++) {

            System.out.print("    ");

            for (int j = 0; j < 3; j++) {
                System.out.printf("|   %s   ", board[i][j]);
            }

            System.out.println("|");
            System.out.println("    +-------+-------+-------+");
        }

        System.out.println();
    }

    public static boolean checkWinner(String[][] board, String mark) {

        for (int i = 0; i < 3; i++) {

            if (board[i][0].equals(mark) &&
                    board[i][1].equals(mark) &&
                    board[i][2].equals(mark)) {

                return true;
            }
        }

        for (int j = 0; j < 3; j++) {

            if (board[0][j].equals(mark) &&
                    board[1][j].equals(mark) &&
                    board[2][j].equals(mark)) {

                return true;
            }
        }

        if (board[0][0].equals(mark) &&
                board[1][1].equals(mark) &&
                board[2][2].equals(mark)) {

            return true;
        }

        if (board[0][2].equals(mark) &&
                board[1][1].equals(mark) &&
                board[2][0].equals(mark)) {

            return true;
        }

        return false;
    }

    public static boolean isBoardFull(String[][] board) {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (board[i][j].equals(" ")) {
                    return false;
                }
            }
        }

        return true;
    }

    public static boolean computerMove(String[][] board, Random random) {

        int emptyCells = 0;

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (board[i][j].equals(" ")) {
                    emptyCells++;
                }
            }
        }

        if (emptyCells == 0) {
            return false;
        }

        int choice = random.nextInt(emptyCells);

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (board[i][j].equals(" ")) {

                    if (choice == 0) {
                        board[i][j] = "O";
                        return true;
                    }

                    choice--;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        boolean playAgain = true;

        System.out.println("Welcome to XO Game!");
        System.out.println("You are X and Computer is O.");

        while (playAgain) {

            String[][] board = createBoard();

            displayBoard(board);

            boolean gameOver = false;

            while (!gameOver) {

                System.out.println("Your turn (X): ");

                System.out.print("Enter row (1-3): ");

                if (!input.hasNextInt()) {
                    System.out.println("Invalid input! Enter a number.");
                    input.next();
                    continue;
                }

                int row = input.nextInt();

                System.out.print("Enter column (1-3): ");

                if (!input.hasNextInt()) {
                    System.out.println("Invalid input! Enter a number.");
                    input.next();
                    continue;
                }

                int column = input.nextInt();

                if (row < 1 || row > 3 || column < 1 || column > 3) {
                    System.out.println("Invalid move! Try again.");
                    continue;
                }

                if (!board[row - 1][column - 1].equals(" ")) {
                    System.out.println("This cell is already occupied!");
                    continue;
                }

                board[row - 1][column - 1] = "X";

                displayBoard(board);

                if (checkWinner(board, "X")) {
                    System.out.println("Congratulations! You win!");
                    gameOver = true;
                    continue;
                }

                if (isBoardFull(board)) {
                    System.out.println("Game over! It's a draw!");
                    gameOver = true;
                    continue;
                }

                System.out.println("Computer is playing...");

                computerMove(board, random);

                displayBoard(board);

                if (checkWinner(board, "O")) {
                    System.out.println("Computer wins! Better luck next time.");
                    gameOver = true;
                    continue;
                }

                if (isBoardFull(board)) {
                    System.out.println("Game over! It's a draw!");
                    gameOver = true;
                }
            }

            while (true) {

                System.out.print("Do you want to play again? (Y/N): ");

                String answer = input.next();

                if (answer.equalsIgnoreCase("Y")) {
                    playAgain = true;
                    break;
                } else if (answer.equalsIgnoreCase("N")) {
                    playAgain = false;
                    break;
                } else {
                    System.out.println("Invalid choice! Enter Y or N.");
                }
            }
        }

        System.out.println("Thank you for playing XO!");

        input.close();
    }
}
