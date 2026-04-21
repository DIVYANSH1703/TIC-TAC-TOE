import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    public static int getInput() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter slot (1-9): ");
        return sc.nextInt();
    }

    public static int getRow(int slot) {
        return (slot - 1) / 3;
    }

    public static int getCol(int slot) {
        return (slot - 1) % 3;
    }

    public static boolean isValidMove(char[][] board, int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        if (board[row][col] != '-') {
            return false;
        }
        return true;
    }

    public static void main(String[] args) {

        char[][] board = new char[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        Random rand = new Random();
        int toss = rand.nextInt(2);

        char player1, player2;
        char currentPlayer;

        if (toss == 0) {
            player1 = 'X';
            player2 = 'O';
            currentPlayer = player1;
            System.out.println("Player 1 starts with X");
        } else {
            player1 = 'O';
            player2 = 'X';
            currentPlayer = player2;
            System.out.println("Player 2 starts with X");
        }

        System.out.println("Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }

        int slot = getInput();
        int row = getRow(slot);
        int col = getCol(slot);

        if (isValidMove(board, row, col)) {
            board[row][col] = currentPlayer;
            System.out.println("Move placed.");
        } else {
            System.out.println("Invalid move.");
        }

        System.out.println("Updated Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}