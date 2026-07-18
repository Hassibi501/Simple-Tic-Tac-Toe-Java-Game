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
        int wins = 0;
        int tracker = 9;



//        gameInputStrings = "OXXOO_OXO";
//
//        if (gameInputStrings.contains("_") == true) {
//            emptySpace = true;
//        }
//
//        board[0][1] = gameInputStrings.charAt(0);
//        board[0][2] = gameInputStrings.charAt(1);
//        board[0][3] = gameInputStrings.charAt(2);
//
//        board[1][1] = gameInputStrings.charAt(3);
//        board[1][2] = gameInputStrings.charAt(4);
//        board[1][3] = gameInputStrings.charAt(5);
//
//        board[2][1] = gameInputStrings.charAt(6);
//        board[2][2] = gameInputStrings.charAt(7);
//        board[2][3] = gameInputStrings.charAt(8);





        printBoard(board);



        while (true) {
            gameInputStrings = scanner.nextLine();

//            if (gameInputStrings.contains("_") == true) {
//                emptySpace = true;
//            }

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



            if (turnTracking == true){
                board[cordX][cordY] = 'X';
                turnTracking = false;

            }
            else {
                board[cordX][cordY] = 'O';
                turnTracking = true;
            }


            // rows
            if (board[0][1] == board[0][2] && board[0][2] == board[0][3] && board[0][1] != '_') {
                wins++;
                System.out.println("row 1  " + board[0][1] + " wins");
                printBoard(board);
                break;
            }
            if (board[1][1] == board[1][2] && board[1][2] == board[1][3] && board[1][1] != '_') {
                wins++;
                System.out.println("row 2  " + board[1][1] + " wins");
                printBoard(board);
                break;
            }
            if (board[2][1] == board[2][2] && board[2][2] == board[2][3] && board[2][1] != '_') {
                wins++;
                System.out.println("row 3  " + board[2][1] + " wins");
                printBoard(board);
                break;
            }
            // Cols
            if (board[0][1] == board[1][1] && board[1][1] == board[2][1] && board[0][1] != '_') {
                wins++;
                System.out.println("col 1  " + board[0][1] + " wins");
                printBoard(board);                break;
            }
            if (board[0][2] == board[1][2] && board[1][2] == board[2][2] && board[0][2] != '_') {
                wins++;
                System.out.println("col 2  " + board[0][2] + " wins");
                printBoard(board);                break;
            }
            if (board[0][3] == board[1][3] && board[1][3] == board[2][3] && board[0][3] != '_') {
                wins++;
                System.out.println("col 3  " + board[0][3] + " wins");
                printBoard(board);
                break;
            }
            // diagonals
            if (board[0][1] == board[1][2] && board[1][2] == board[2][3] && board[0][1] != '_') {
                wins++;
                System.out.println("diag 1  " + board[0][1] + " wins");
                printBoard(board);
                break;
            }
            if (board[0][3] == board[1][2] && board[1][2] == board[2][1] && board[0][3] != '_') {
                wins++;
                System.out.println("diag 2  " + board[0][3] + " wins");
                System.out.println("board[0][3] == board[1][2]: " + board[0][3] + " == " + board[1][2] + "\nboard[1][2] == board[2][1]: " + board[0][3] + " == " + board[1][2]);
                printBoard(board);
                break;
            }





                // if wins == 0 then game is draw
                // or its not finished
//                if (wins >= 1 || wins == 0) {
//                    break;
//                }



        printBoard(board);
        tracker--;
//            for (int i = 0; i < board.length; i++) {
//                for (int j = 0; i < board[0].length; j++) {
//                    if (board[i][j] == '_') {
//                        tracker++;
//                    }
//                }
//            }

            if (tracker == 0){
                System.out.println("Draw");
                break;
            }
//            System.out.println("Wins: " + wins);
//
//            if (xTracker - oTracker > 1 || oTracker - xTracker > 1) {
//                System.out.print("Impossible");
//            }
//            else if (wins > 1) {
//                System.out.print("Impossible");
//            }
//            else if (xWon == true) {
//                System.out.print("X wins");
//                break;
//            }
//            else if (oWon == true) {
//                System.out.print("O wins");
//            }
//            else if (xWon == false && oWon == false && emptySpace == true) {
//                System.out.print("Game not finished");
//            }
//            else if (xWon == false && oWon == false) {
//                System.out.print("Draw");
//            }
//            else {
//                System.out.print("edge case");
//            }
        }





/*
        0 1 2  3 4 5  6 7 8

        0 1 2
        3 4 5
        6 7 8

 */


//        for (int i = 0; i < 9; i++) {
//
//            if (gameInputStrings.charAt(i) == gameInputStrings.charAt(i) && gameInputStrings.charAt(i) == gameInputStrings.charAt(i)) {
//                System.out.print("it " + i + ": " + gameInputStrings.charAt(i) + " = it " + i + ": " + gameInputStrings.charAt(i) + " and it " + i + ": " + gameInputStrings.charAt(i) + " = it " + i + ": " + gameInputStrings.charAt(i));
//
//            }
//            int count = 6;
//            if (gameInputStrings.charAt(i) == gameInputStrings.charAt(i+3) && gameInputStrings.charAt(i+3) == gameInputStrings.charAt(count)) {
//                System.out.print("COl " + i + ": " + gameInputStrings.charAt(i) + " = COL " + (i + 3) + ": " + gameInputStrings.charAt(i + 3) + " and COL " + (i + 3) + ": " + gameInputStrings.charAt(i + 2) + " = COL " + (i + 6) + ": " + gameInputStrings.charAt(i + 6));
//            }
        //count++;
//            }
//        int count = 0;
//        for (int i = 0; i < 11; i++) {

//            if (gameInputStrings.charAt(i + 3) == gameInputStrings.charAt(i+3)) {
//
//            }
//
//            if (gameInputStrings.charAt(i) == gameInputStrings.charAt(i+3) && gameInputStrings.charAt(i+3) == gameInputStrings.charAt(i+6)) {
//                System.out.print("COl " + i + ": " + gameInputStrings.charAt(i) + " = COL " + (i + 3) + ": " + gameInputStrings.charAt(i + 3) + " and COL " + (i + 3) + ": " + gameInputStrings.charAt(i + 2) + " = COL " + (i + 6) + ": " + gameInputStrings.charAt(i + 6));
//            }

//
//            if (i <= 2 && gameInputStrings.charAt(i) == gameInputStrings.charAt(i+1)) {
//                count++;
//                if  (count == 3) {
//                    System.out.print("1. True: count = "  + count);
//                    count = 0;
//                }
//            }
//            else if (i <= 5 && gameInputStrings.charAt(i) == gameInputStrings.charAt(i+1)) {
//                count++;
//                if  (count == 3) {
//                    System.out.print("2. True: count = "  + count);
//                    count = 0;
//                }
//            }
//            else if (i < 8 && gameInputStrings.charAt(i) == gameInputStrings.charAt(i+1)) {
//                count++;
//                if  (count == 3) {
//                    System.out.print("3. True: count = "  + count);
//                    count = 0;
//                }
//            }
//        }



//        int xTracker = 0 , oTracker = 0;
//        boolean xWon = false,  oWon = false;
//        for (int i = 0; i < board[0].length; i++) {
//            if (i  < 4 && i > 0) {
        //System.out.print(Character.valueOf(board[0][i]) + " ");
//            }
//            for (int j = 0; j < board[0].length; j++) {
//
//
//                //System.out.print(Character.valueOf(board[i][1]) + " ");
//
//                if (board[i][j] == 'X') {
//                    xTracker++;
//                }
//                if (board[i][j] == 'O') {
//                    oTracker++;
//                }
//
//                if (xTracker == 3) {
//                    xWon = true;
//                }
//                if (oTracker == 3) {
//                    oWon = true;
//                }
//            }


//        }
//
//        xTracker = 0;
//        oTracker = 0;
//        for (int i = 0; i < gameInputStrings.length(); i++) {
//            if  (gameInputStrings.charAt(i) == 'X') {
//                xTracker ++;
//            }
//            else if (gameInputStrings.charAt(i) == 'O') {
//                oTracker ++;
//            }
//
//        }
//        System.out.println();
//        System.out.println("X = " + xTracker + "\nO = " + oTracker);
//        System.out.println("X WON = " + xWon + " O Won =  " + oWon);
//        if (xTracker - oTracker > 1 || oTracker - xTracker > 1) {
//            System.out.print("1Impossible");
//        }
//        else if (xWon == true && oWon == true) {
//            System.out.print("2Impossible");
//        }
//        else if (xWon == true) {
//            System.out.println("X wins");
//        }
//        else if (oWon == true) {
//            System.out.println("O wins");
//        }
//        else {
//            System.out.print("Good");
//        }


        scanner.close();
    }
}
