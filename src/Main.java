
import java.util.Scanner;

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

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[][] board = createBoard();

        while (true) {

            System.out.println("Enter row (1-3): ");
            int row = input.nextInt();

            System.out.println("Enter column (1-3): ");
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
        }
    }
}
