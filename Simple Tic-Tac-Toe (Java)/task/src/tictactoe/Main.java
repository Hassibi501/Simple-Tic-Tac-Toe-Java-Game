package tictactoe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void printBoard (char[][] board) {
        System.out.println("---------");
        for (int i = 0; i < board.length;  i++) {
            for (int j = 0; j < board[0].length; j++) {
                System.out.print(Character.valueOf(board[i][j]) + " ");
            }
            if (i != board.length-1) {
                System.out.println();
            }
        }
        System.out.println("\n---------");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        char[][] board = {{'|', '_', '_', '_', '|'}, {'|', '_', '_', '_', '|'}, {'|', '_', '_', '_', '|'}};
        String gameInputStrings = "";
        boolean turnTracking = true;
        int tracker = 9;

        printBoard(board);

        while (true) {
            gameInputStrings = scanner.nextLine();

            // User input error handling logic
            if  (!gameInputStrings.matches("\\d\\s\\d")) {
                System.out.println("You should enter numbers!");
                continue;
            }
            if  (!gameInputStrings.matches("[123]\\s[123]")) {
                System.out.println("Coordinates should be from 1 to 3!");
                continue;
            }

            int cordX = Integer.parseInt(String.valueOf(gameInputStrings.charAt(0)));
            int cordY = Integer.parseInt(String.valueOf(gameInputStrings.charAt(2)));
            // Have to decrees cordX by 1 to convert to 0 based indexing
            cordX--;

            if (board[cordX][cordY] != '_') {
                System.out.println("This cell is occupied! Choose another one!");
                continue;
            }

            // Player turn logic
            if (turnTracking == true){
                board[cordX][cordY] = 'X';
                turnTracking = false;
            }
            else {
                board[cordX][cordY] = 'O';
                turnTracking = true;
            }

            // Gam win logic
            // rows
            if (board[0][1] == board[0][2] && board[0][2] == board[0][3] && board[0][1] != '_') {
                printBoard(board);
                System.out.println(board[0][1] + " wins");
                break;
            }
            if (board[1][1] == board[1][2] && board[1][2] == board[1][3] && board[1][1] != '_') {
                printBoard(board);
                System.out.println(board[1][1] + " wins");
                break;
            }
            if (board[2][1] == board[2][2] && board[2][2] == board[2][3] && board[2][1] != '_') {
                printBoard(board);
                System.out.println("row 3  " + board[2][1] + " wins");
                break;
            }
            // Cols
            if (board[0][1] == board[1][1] && board[1][1] == board[2][1] && board[0][1] != '_') {
                printBoard(board);
                System.out.println(board[0][1] + " wins");
                break;
            }
            if (board[0][2] == board[1][2] && board[1][2] == board[2][2] && board[0][2] != '_') {
                printBoard(board);
                System.out.println(board[0][2] + " wins");
                break;
            }
            if (board[0][3] == board[1][3] && board[1][3] == board[2][3] && board[0][3] != '_') {
                printBoard(board);
                System.out.println(board[0][3] + " wins");
                break;
            }
            // diagonals
            if (board[0][1] == board[1][2] && board[1][2] == board[2][3] && board[0][1] != '_') {
                printBoard(board);
                System.out.println(board[0][1] + " wins");
                break;
            }
            if (board[0][3] == board[1][2] && board[1][2] == board[2][1] && board[0][3] != '_') {
                printBoard(board);
                System.out.println(board[0][3] + " wins");
                break;
            }

            printBoard(board);

            // Each loop decrements the 9 chars '_' by 1 to handle draw case
            tracker--;
            if (tracker == 0){
                System.out.println("Draw");
                break;
            }
        }

        scanner.close();
    }
}
