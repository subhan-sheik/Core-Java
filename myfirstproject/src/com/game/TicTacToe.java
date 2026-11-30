package com.game;

import java.util.Scanner;

public class TicTacToe {

	static char[][] board = { { ' ', ' ', ' ' }, { ' ', ' ', ' ' }, { ' ', ' ', ' ' } };
	static Scanner sc = new Scanner(System.in);

	static void initializeBoard() {
		System.out.println("--------------Welcome Tic Tac Toe Game--------------");
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				board[i][j] = ' ';
			}
		}
	}

	static void displayBoard() {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(" " + board[i][j] + " ");
				if (j < 2) {
					System.out.print("|");
				}
			}
			System.out.println();
			if (i < 2) {
				System.out.println("-----------");
			}
		}
	}

	static boolean checkWinner(char player) {

		// Check rows
		for (int i = 0; i < 3; i++) {
			if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
				return true;
			}
		}

		// Check columns
		for (int j = 0; j < 3; j++) {
			if (board[0][j] == player && board[1][j] == player && board[2][j] == player) {
				return true;
			}
		}

		// Check diagonals
		if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
			return true;
		}

		if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
			return true;
		}
		return false;
	}

	static boolean checkDraw() {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (board[i][j] == ' ') {
					return false;
				}
			}
		}
		return true;
	}

	public static void main(String[] args) {
		
		char choice;
		do {
		initializeBoard();
		char currentPlayer = 'X';
		while (true) {
			displayBoard();
			System.out.println("Player " + currentPlayer + ", enter position (1-9): ");
			int position = sc.nextInt();
			if (position < 1 || position > 9) {
				System.out.println("Invalid position!");
				continue;
			}

			int row = (position - 1) / 3;
			int col = (position - 1) % 3;

			if (board[row][col] != ' ') {
				System.out.println("Position already occupied!");
				continue;
			}
			board[row][col] = currentPlayer;
			if (checkWinner(currentPlayer)) {
				displayBoard();
				System.out.println("Player " + currentPlayer + " Wins!");
				break;
			}

			if (checkDraw()) {
				displayBoard();
				System.out.println("Game Draw!");
				break;
			}
			currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
		}
		System.out.println("Do You Want To Continue? Click(Y/N)");
		choice=sc.next().charAt(0);
		}while(choice=='Y'||choice=='y');
		System.out.println("Thank you for playing!");
		
		sc.close();
	}

}
