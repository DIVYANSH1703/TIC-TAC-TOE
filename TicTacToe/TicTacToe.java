import java.util.Random;

public class TicTacToe {
    public static void main(String[] args) {

        char[][] board = new char[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        // toss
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
    }
}