package tictactoe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        char[][] board = {{'|', '1', '2', '3', '|'}, {'|', '4', '5', '6', '|'}, {'|', '7', '8', '9', '|'}};
        int xTracker = 0 , oTracker = 0;
        boolean xWon = false,  oWon = false , emptySpace = false;

        String userInput = scanner.next();
        //String userInput = "_XXOO_OX_";

        if (userInput.contains("_") == true) {
            emptySpace = true;
        }

        board[0][1] = userInput.charAt(0);
        board[0][2] = userInput.charAt(1);
        board[0][3] = userInput.charAt(2);

        board[1][1] = userInput.charAt(3);
        board[1][2] = userInput.charAt(4);
        board[1][3] = userInput.charAt(5);

        board[2][1] = userInput.charAt(6);
        board[2][2] = userInput.charAt(7);
        board[2][3] = userInput.charAt(8);

        System.out.println("---------");
        for (int i = 0; i < board.length;  i++) {
            for (int j = 0; j < board[0].length; j++) {
                System.out.print(Character.valueOf(board[i][j]) + " ");
                if (board[i][j] == 'X') {
                    xTracker++;
                }
                if (board[i][j] == 'O') {
                    oTracker++;
                }
            }
            if (i != board.length-1) {
                System.out.println();
            }
        }
        System.out.println("\n---------");

        // Basic game interactivity logic
        scanner.next();
        while (true) {
            String gameInputStrings = scanner.nextLine();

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
            cordX--; // have to decrees cordX by 1 to access the right rows in board (0,1,2) = (1-1,2-1,3-1)

            if (board[cordX][cordY] != '_') {
                System.out.println("This cell is occupied! Choose another one!");
                continue;
            }
            board[cordX][cordY] = 'X';

            break;
        }
        System.out.println("---------");
        for (int i = 0; i < board.length;  i++) {
            for (int j = 0; j < board[0].length; j++) {
                System.out.print(Character.valueOf(board[i][j]) + " ");
                if (board[i][j] == 'X') {
                    xTracker++;
                }
                if (board[i][j] == 'O') {
                    oTracker++;
                }
            }
            if (i != board.length-1) {
                System.out.println();
            }
        }
        System.out.print("\n---------");

        // Game status logic
//        int wins = 0;
//        while (true) {
//
//            if (userInput.charAt(0) == userInput.charAt(1) && userInput.charAt(1) == userInput.charAt(2)) {
//                wins++;
//                System.out.println("Row 1 won: char:" + userInput.charAt(0));
//
//                if (userInput.charAt(0) == 'X') {
//                    xWon = true;
//                }
//                else {
//                    oWon = true;
//                }
//            }
//
//            if (userInput.charAt(3) == userInput.charAt(4) && userInput.charAt(4) == userInput.charAt(5)) {
//                wins++;
//                System.out.println("Row 2 won: char:" + userInput.charAt(3));
//
//                if (userInput.charAt(0) == 'X') {
//                    xWon = true;
//                }
//                else {
//                    oWon = true;
//                }
//            }
//
//            if (userInput.charAt(6) == userInput.charAt(7) && userInput.charAt(7) == userInput.charAt(8)) {
//                wins++;
//                System.out.println("Row 3 won: char:" + userInput.charAt(6));
//                if (userInput.charAt(0) == 'X') {
//                    xWon = true;
//                }
//                else {
//                    oWon = true;
//                }
//            }
//            //cols
//
//            if (userInput.charAt(0) == userInput.charAt(3) && userInput.charAt(3) == userInput.charAt(6)) {
//                wins++;
//                System.out.println("Col 1 won: char:" + userInput.charAt(0));
//                if (userInput.charAt(0) == 'X') {
//                    xWon = true;
//                }
//                else {
//                    oWon = true;
//                }
//            }
//
//            if (userInput.charAt(1) == userInput.charAt(4) && userInput.charAt(4) == userInput.charAt(7)) {
//                wins++;
//                System.out.println("Col 2 won: char:" + userInput.charAt(1));
//                if (userInput.charAt(0) == 'X') {
//                    xWon = true;
//                }
//                else {
//                    oWon = true;
//                }
//            }
//
//            if (userInput.charAt(2) == userInput.charAt(5) && userInput.charAt(5) == userInput.charAt(8)) {
//                wins++;
//                System.out.println("Col 3 won: char:" + userInput.charAt(2));
//                if (userInput.charAt(2) == 'X') {
//                    xWon = true;
//                }
//                else {
//                    oWon = true;
//                }
//            }
//
//            //diagonal
//
//            if (userInput.charAt(0) == userInput.charAt(4) && userInput.charAt(4) == userInput.charAt(8)) {
//                wins++;
//                System.out.println("Diagonal right won: char:" + userInput.charAt(4));
//                if (userInput.charAt(0) == 'X') {
//                    xWon = true;
//                }
//                else {
//                    oWon = true;
//                }
//            }
//
//            if (userInput.charAt(2) == userInput.charAt(4) && userInput.charAt(4) == userInput.charAt(6)) {
//                wins++;
//                System.out.println("Diagonal left won: char:" + userInput.charAt(4));
//                if (userInput.charAt(0) == 'X') {
//                    xWon = true;
//                }
//                else {
//                    oWon = true;
//                }
//            }
////         // draw
////         if (wins == 0) {
////             break;
////         }
//
//
//            // if wins == 0 then game is draw
//            // or its not finished
//            if (wins >= 1 || wins == 0) {
//                break;
//            }
//        }


        // Printing game status
//        if (xTracker - oTracker > 1 || oTracker - xTracker > 1) {
//            System.out.print("Impossible");
//        }
//        else if (wins > 1) {
//            System.out.print("Impossible");
//        }
//        else if (xWon == true) {
//            System.out.print("X wins");
//        }
//        else if (oWon == true) {
//            System.out.print("O wins");
//        }
//        else if (xWon == false && oWon == false && emptySpace == true) {
//            System.out.print("Game not finished");
//        }
//        else if (xWon == false && oWon == false) {
//            System.out.print("Draw");
//        }
//        else {
//            System.out.print("edge case");
//        }

        scanner.close();
    }
}
