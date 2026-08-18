package com.example;

/*
Interview prompt
Tic Tac Toe is a simple two-player game where players take turns marking X or O on a 3×3 grid. 
The objective is to be the first to align three of your symbols horizontally, vertically, or 
diagonally, upon which you win the game.

Part 1:

Come up with a class TicTacToe that represents a game of tic-tac-toe. Maintain board state, and
design the method execute_move with the below signature. 

Note: No AI agent/completion can be used for this phase. Please disable tab completions in your
IDE.
*/

class Move {
    char player;
    int x;
    int y;

    Move(char player, int x, int y) {
        this.player = player;
        this.x = x;
        this.y = y;
    }
}

class GameResult {
    boolean isValid;
    String gameState;

    GameResult(boolean isValid, String gameState) {
        this.isValid = isValid;
        this.gameState = gameState;
    }

    @Override
    public String toString() {
        String isValidStr = isValid ? "True" : "False";
        return isValidStr + ", " + gameState;
    }
}

class TicTacToe {
    private char currentPlayer;
    private char[][] board;
    private String gameState;

    public TicTacToe() {
        // Initialize implementation here

        /**
         * init 2D array of char, 'X', 'O', 3x3
         */
        this.currentPlayer = 'X';
        this.board = new char[3][3];
        this.gameState = "Ongoing";
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                this.board[i][j] = '.';
            }
        }
    }

    public GameResult executeMove(Move move) {
        /*
         * Attempts to place the move's symbol at (move.x, move.y).
         * Returns GameResult with (is_valid_move, game_state).
         * 
         * Possible game states:
         * - "X wins" - Player X has three in a row
         * - "O wins" - Player O has three in a row
         * - "Draw" - Board is full with no winner
         * - "Ongoing" - Game is still in progress
         */

        // Implementation goes here

        /*
         * validate move first:
         * invalide moves: out of bounds 3x3, move to already-occupied cells, play X
         * cannot place 'O' to cells and vice versa
         * 
         * after the move:
         * check the game state.
         * the game is ended if:
         * one player wins (3 'X' or 3 'O' in a row/column/diagonal
         * or all cells are occupied and no one wins
         */

        // validate move first
        if (move.x < 0 || move.x >= 3 || move.y < 0 || move.x >= 3 || currentPlayer != move.player) {
            return new GameResult(false, "Ongoing");
        }
        if (board[move.x][move.y] != '.') { // occupied cell
            return new GameResult(false, "Ongoing");
        }

        // move
        board[move.x][move.y] = move.player;

        // check state after the move

        // check if a player wins on rows:
        for (int r = 0; r < 3; r++) {
            if (board[r][0] == 'X' && board[r][1] == 'X' && board[r][2] == 'X') {
                return new GameResult(true, "X wins");
            }
            if (board[r][0] == 'O' && board[r][1] == 'O' && board[r][2] == 'O') {
                return new GameResult(true, "O wins");
            }
        }

        // check if a player wins on columns:
        for (int c = 0; c < 3; c++) {
            if (board[0][c] == 'X' && board[1][c] == 'X' && board[2][c] == 'X') {
                return new GameResult(true, "X wins");
            }
            if (board[0][c] == 'O' && board[1][c] == 'O' && board[2][c] == 'O') {
                return new GameResult(true, "O wins");
            }
        }

        // check if a player wins on diagonals

        // left-right, top-down diagonal
        if (board[0][0] == 'X' && board[1][1] == 'X' && board[2][2] == 'X') {
            return new GameResult(true, "X wins");
        }
        if (board[0][0] == 'O' && board[1][1] == 'O' && board[2][2] == 'O') {
            return new GameResult(true, "O wins");
        }

        // the other diagonal
        if (board[0][2] == 'X' && board[1][1] == 'X' && board[2][0] == 'X') {
            return new GameResult(true, "X wins");
        }
        if (board[0][2] == 'O' && board[1][1] == 'O' && board[2][0] == 'O') {
            return new GameResult(true, "O wins");
        }

        // check if game is draw
        int cntOccupied = 0;
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                cntOccupied += board[r][c] != '.' ? 1 : 0;
            }
        }

        if (cntOccupied == 9) {
            return new GameResult(true, "Draw");
        }

        if (currentPlayer == 'X')
            currentPlayer = 'O';
        else
            currentPlayer = 'X';

        return new GameResult(true, "Ongoing");
    }
}

public class TicTacToeGame {
    public static void main(String[] args) {
        // Test cases
        Move[][] testCases = {
                {
                        new Move('X', 0, 0), // True, Ongoing
                        new Move('O', 1, 1), // True, Ongoing
                        new Move('X', 1, 0), // True, Ongoing
                        new Move('O', 2, 0), // True, Ongoing
                        new Move('X', 0, 2), // True, Ongoing
                        new Move('O', 0, 1), // True, Ongoing
                        new Move('X', 0, 1), // False, Ongoing (invalid move)
                        new Move('X', 2, 2), // True, Ongoing
                        new Move('O', 2, 1) // True, O wins
                },
                {
                        new Move('X', 1, 1), // True, Ongoing
                        new Move('O', 0, 1), // True, Ongoing
                        new Move('X', 1, 0), // True, Ongoing
                        new Move('O', 1, 2), // True, Ongoing
                        new Move('X', 0, 0), // True, Ongoing
                        new Move('O', 2, 0), // True, Ongoing
                        new Move('X', 2, 2) // True, X wins
                },
                {
                        new Move('X', 0, 0), // True, Ongoing
                        new Move('O', 0, 1), // True, Ongoing
                        new Move('X', 0, 2), // True, Ongoing
                        new Move('O', 1, 1), // True, Ongoing
                        new Move('X', 1, 0), // True, Ongoing
                        new Move('O', 1, 2), // True, Ongoing
                        new Move('X', 2, 1), // True, Ongoing
                        new Move('O', 2, 0), // True, Ongoing
                        new Move('X', 2, 2), // True, Draw
                }
        };

        for (Move[] move : testCases) {
            TicTacToe ticTacToe = new TicTacToe();
            for (Move m : move) {
                GameResult gameResult = ticTacToe.executeMove(m);
                System.out.println(gameResult);
            }
            System.out.println("-----");
        }
    }
}
