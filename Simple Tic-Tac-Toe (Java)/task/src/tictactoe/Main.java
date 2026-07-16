package tictactoe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

//        ArrayList<Character> boardRow1 = new ArrayList<>(Arrays.asList('|','|'));
//        ArrayList<Character> boardRow2 = new ArrayList<>(Arrays.asList('|','|'));
//        ArrayList<Character> boardRow3 = new ArrayList<>(Arrays.asList('|','|'));

        char[][] board = {{'|', '1', '2', '3', '|'}, {'|', '4', '5', '6', '|'}, {'|', '7', '8', '9', '|'}};
        int xTracker = 0 , oTracker = 0;
        boolean xWon = false,  oWon = false , emptySpace = false;



        System.out.println(Arrays.deepToString(board));

        //String userInput = scanner.next();
        String userInput = "_XXOO_OX_";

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

        System.out.println(Arrays.deepToString(board));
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
        System.out.println("\n---------");




/*
        0 1 2  3 4 5  6 7 8

        0 1 2
        3 4 5
        6 7 8

 */
        int wins = 0;
        while (true) {

            if (userInput.charAt(0) == userInput.charAt(1) && userInput.charAt(1) == userInput.charAt(2)) {
                wins++;
                System.out.println("Row 1 won: char:" + userInput.charAt(0));

                if (userInput.charAt(0) == 'X') {
                    xWon = true;
                }
                else {
                    oWon = true;
                }
            }

            if (userInput.charAt(3) == userInput.charAt(4) && userInput.charAt(4) == userInput.charAt(5)) {
                wins++;
                System.out.println("Row 2 won: char:" + userInput.charAt(3));

                if (userInput.charAt(0) == 'X') {
                    xWon = true;
                }
                else {
                    oWon = true;
                }
            }

            if (userInput.charAt(6) == userInput.charAt(7) && userInput.charAt(7) == userInput.charAt(8)) {
                wins++;
                System.out.println("Row 3 won: char:" + userInput.charAt(6));
                if (userInput.charAt(0) == 'X') {
                    xWon = true;
                }
                else {
                    oWon = true;
                }
            }
            //cols

            if (userInput.charAt(0) == userInput.charAt(3) && userInput.charAt(3) == userInput.charAt(6)) {
                wins++;
                System.out.println("Col 1 won: char:" + userInput.charAt(0));
                if (userInput.charAt(0) == 'X') {
                    xWon = true;
                }
                else {
                    oWon = true;
                }
            }

            if (userInput.charAt(1) == userInput.charAt(4) && userInput.charAt(4) == userInput.charAt(7)) {
                wins++;
                System.out.println("Col 2 won: char:" + userInput.charAt(1));
                if (userInput.charAt(0) == 'X') {
                    xWon = true;
                }
                else {
                    oWon = true;
                }
            }

            if (userInput.charAt(2) == userInput.charAt(5) && userInput.charAt(5) == userInput.charAt(8)) {
                wins++;
                System.out.println("Col 3 won: char:" + userInput.charAt(2));
                if (userInput.charAt(2) == 'X') {
                    xWon = true;
                }
                else {
                    oWon = true;
                }
            }

            //diagonal

            if (userInput.charAt(0) == userInput.charAt(4) && userInput.charAt(4) == userInput.charAt(8)) {
                wins++;
                System.out.println("Diagonal right won: char:" + userInput.charAt(4));
                if (userInput.charAt(0) == 'X') {
                    xWon = true;
                }
                else {
                    oWon = true;
                }
            }

            if (userInput.charAt(2) == userInput.charAt(4) && userInput.charAt(4) == userInput.charAt(6)) {
                wins++;
                System.out.println("Diagonal left won: char:" + userInput.charAt(4));
                if (userInput.charAt(0) == 'X') {
                    xWon = true;
                }
                else {
                    oWon = true;
                }
            }
//         // draw
//         if (wins == 0) {
//             break;
//         }


            // if wins == 0 then game is draw
            // or its not finished
            if (wins >= 1 || wins == 0) {
                break;
            }
        }


        System.out.println("Wins: " + wins);

        if (xTracker - oTracker > 1 || oTracker - xTracker > 1) {
            System.out.print("Impossible");
        }
        else if (wins > 1) {
            System.out.print("Impossible");
        }
        else if (xWon == true) {
            System.out.print("X wins");
        }
        else if (oWon == true) {
            System.out.print("O wins");
        }
        else if (xWon == false && oWon == false && emptySpace == true) {
            System.out.print("Game not finished");
        }
        else if (xWon == false && oWon == false) {
            System.out.print("Draw");
        }
        else {
            System.out.print("edge case");
        }

//        for (int i = 0; i < 9; i++) {
//
//            if (userInput.charAt(i) == userInput.charAt(i) && userInput.charAt(i) == userInput.charAt(i)) {
//                System.out.print("it " + i + ": " + userInput.charAt(i) + " = it " + i + ": " + userInput.charAt(i) + " and it " + i + ": " + userInput.charAt(i) + " = it " + i + ": " + userInput.charAt(i));
//
//            }
//            int count = 6;
//            if (userInput.charAt(i) == userInput.charAt(i+3) && userInput.charAt(i+3) == userInput.charAt(count)) {
//                System.out.print("COl " + i + ": " + userInput.charAt(i) + " = COL " + (i + 3) + ": " + userInput.charAt(i + 3) + " and COL " + (i + 3) + ": " + userInput.charAt(i + 2) + " = COL " + (i + 6) + ": " + userInput.charAt(i + 6));
//            }
        //count++;
//            }
//        int count = 0;
//        for (int i = 0; i < 11; i++) {

//            if (userInput.charAt(i + 3) == userInput.charAt(i+3)) {
//
//            }
//
//            if (userInput.charAt(i) == userInput.charAt(i+3) && userInput.charAt(i+3) == userInput.charAt(i+6)) {
//                System.out.print("COl " + i + ": " + userInput.charAt(i) + " = COL " + (i + 3) + ": " + userInput.charAt(i + 3) + " and COL " + (i + 3) + ": " + userInput.charAt(i + 2) + " = COL " + (i + 6) + ": " + userInput.charAt(i + 6));
//            }

//
//            if (i <= 2 && userInput.charAt(i) == userInput.charAt(i+1)) {
//                count++;
//                if  (count == 3) {
//                    System.out.print("1. True: count = "  + count);
//                    count = 0;
//                }
//            }
//            else if (i <= 5 && userInput.charAt(i) == userInput.charAt(i+1)) {
//                count++;
//                if  (count == 3) {
//                    System.out.print("2. True: count = "  + count);
//                    count = 0;
//                }
//            }
//            else if (i < 8 && userInput.charAt(i) == userInput.charAt(i+1)) {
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
//        for (int i = 0; i < userInput.length(); i++) {
//            if  (userInput.charAt(i) == 'X') {
//                xTracker ++;
//            }
//            else if (userInput.charAt(i) == 'O') {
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
