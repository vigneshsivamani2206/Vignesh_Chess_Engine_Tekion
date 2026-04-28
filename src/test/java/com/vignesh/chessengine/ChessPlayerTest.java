package com.vignesh.chessengine;

import com.vignesh.chessengine.chess.ChessPlayer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ChessPlayerTest {

    private char[][] initBoard() {
        String[] input = {
                "rnbqkbnr",
                "pppppppp",
                "........",
                "........",
                "........",
                "........",
                "PPPPPPPP",
                "RNBQKBNR"
        };

        char[][] board = new char[8][8];
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                board[i][j] = input[i].charAt(j);
            }
        }
        return board;
    }

    @Test
    void testValidPawnMove() {
        char[][] board = initBoard();

        assertTrue(ChessPlayer.isValidMove(board, "e2", "e4", true));
    }

    @Test
    void testInvalidPawnMove() {
        char[][] board = initBoard();

        assertFalse(ChessPlayer.isValidMove(board, "e2", "e5", true));
    }

    //test case for Knight Movement
    @Test
    void testKnightMove() {
        char[][] board = initBoard();

        assertTrue(ChessPlayer.isValidMove(board, "g1", "f3", true));
    }

    //testing blocked path rook move
    @Test
    void testBlockedRookMove() {
        char[][] board = initBoard();

        // rook blocked by pawn
        assertFalse(ChessPlayer.isValidMove(board, "a1", "a3", true));
    }

    //testing capture move
    @Test
    void testCaptureMove() {
        char[][] board = initBoard();

        // simulate pawn forward
        ChessPlayer.makeMove(board, "e2", "e4");
        ChessPlayer.makeMove(board, "d7", "d5");

        assertTrue(ChessPlayer.isValidMove(board, "e4", "d5", true));
    }

    //test making empty move
    @Test
    void testMakeMove() {
        char[][] board = initBoard();

        ChessPlayer.makeMove(board, "e2", "e4");

        assertEquals('.', board[6][4]); // e2 empty
        assertEquals('P', board[4][4]); // e4 has pawn
    }

    //checkmate testing
    @Test
    void testCheckmate() {
        char[][] board = initBoard();

        // Fool's mate
        ChessPlayer.makeMove(board, "f2", "f3");
        ChessPlayer.makeMove(board, "e7", "e5");
        ChessPlayer.makeMove(board, "g2", "g4");
        ChessPlayer.makeMove(board, "d8", "h4");

        assertTrue(ChessPlayer.isCheckmate(board, true)); // white is checkmated
    }

    //testing draw
    @Test
    void testDraw() {
        char[][] board = new char[8][8];

        // empty board
        for (int i = 0; i < 8; i++)
            for (int j = 0; j < 8; j++)
                board[i][j] = '.';

        board[0][0] = 'k';
        board[7][7] = 'K';

        assertTrue(ChessPlayer.isDraw(board));
    }
}
