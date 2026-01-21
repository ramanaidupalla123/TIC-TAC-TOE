import java.util.Scanner;

public class Main{

    private static char[][] board = new char[3][3];
    private static char currentPlayer = 'X';
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        printInstructions();

        boolean playAgain;
        do {
            initializeBoard();
            playGame();
            playAgain = askPlayAgain();
        } while (playAgain);

        System.out.println("Thanks for playing Tic Tac Toe!");
    }
    // ---------- Game Flow ----------
    private static void playGame() {
        boolean gameEnded = false;
        while (!gameEnded) {
            printBoard();
            makeMove();
            if (checkWinner()) {
                printBoard();
                System.out.println("Player " + currentPlayer + " wins!");
                gameEnded = true;
            } else if (isBoardFull()) {
                printBoard();
                System.out.println("Game ended in a draw!");
                gameEnded = true;
            } else {
                switchPlayer();
            }
        }
    }
    // ---------- Board Methods ----------
    private static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
        currentPlayer = 'X';
    }
    private static void printBoard() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2) {
                System.out.println("---+---+---");
            }
        }
        System.out.println();
    }
    // ---------- Player Input ----------
    private static void makeMove() {
        int row, col;
        while (true) {
            System.out.print("Player " + currentPlayer + ", enter row and column (0-2): ");
            row = sc.nextInt();
            col = sc.nextInt();
            if (isValidMove(row, col)) {
                board[row][col] = currentPlayer;
                break;
            } else {
                System.out.println("Invalid move. Try again.");
            }
        }
    }
    private static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 &&
               col >= 0 && col < 3 &&
               board[row][col] == ' ';
    }
    // ---------- Game Status ----------
    private static boolean checkWinner() {
        // Rows & Columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == currentPlayer &&
                 board[i][1] == currentPlayer &&
                 board[i][2] == currentPlayer) ||

                (board[0][i] == currentPlayer &&
                 board[1][i] == currentPlayer &&
                 board[2][i] == currentPlayer)) {
                return true;
            }
        }
        // Diagonals
        return (board[0][0] == currentPlayer &&
                board[1][1] == currentPlayer &&
                board[2][2] == currentPlayer) ||

               (board[0][2] == currentPlayer &&
                board[1][1] == currentPlayer &&
                board[2][0] == currentPlayer);
    }
    private static boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
    private static void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }
    // ---------- Replay & Instructions ----------
    private static boolean askPlayAgain() {
        System.out.print("Do you want to play again? (y/n): ");
        return sc.next().equalsIgnoreCase("y");
    }
    private static void printInstructions() {
        System.out.println("===== Tic Tac Toe =====");
        System.out.println("Players take turns entering row and column numbers.");
        System.out.println("Rows and columns are numbered from 0 to 2.");
        System.out.println("Example input: 0 1");
        System.out.println("Player X goes first.");
        System.out.println("=======================\n");
    }
}
