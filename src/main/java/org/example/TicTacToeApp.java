package org.example;

public class TicTacToeApp {

    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        System.out.println("=== Tic Tac Toe ===");

        initializeBoard();
        printBoard();
    }

    public static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    public static void printBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}