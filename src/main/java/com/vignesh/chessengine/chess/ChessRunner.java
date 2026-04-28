package com.vignesh.chessengine.chess;

import com.vignesh.chessengine.chess.ChessPlayer;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class ChessRunner implements CommandLineRunner {

    @Override
    public void run(String... args) {
        char[][] chessBoard = new char[8][8];

        String[] boardInput = {
                "rnbqkbnr",
                "pppppppp",
                "........",
                "........",
                "........",
                "........",
                "PPPPPPPP",
                "RNBQKBNR"
        };

        // Initialize board
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                chessBoard[i][j] = boardInput[i].charAt(j);
            }
        }

        printChessBoard(chessBoard);

        Scanner scanner = new Scanner(System.in);

        // 👇 Your existing logic reused
        ChessPlayer.playChessGame(chessBoard, scanner);
    }

    public static void printChessBoard(char[][] board) {
        for (char[] row : board) {
            for (char piece : row) {
                System.out.print(piece + " ");
            }
            System.out.println();
        }
    }
}