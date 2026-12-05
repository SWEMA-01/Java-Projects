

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

        String[][] board = createBoard();

        displayBoard(board);
    }
}
