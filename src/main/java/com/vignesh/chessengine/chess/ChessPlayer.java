package com.vignesh.chessengine.chess;

import java.util.Scanner;
import com.vignesh.chessengine.chess.ChessRunner;

public class ChessPlayer {
    public static void playChessGame(char[][] chessBoard, Scanner scanner) {
        boolean isWhiteTurn = true;
        while (true) {
            System.out.println((isWhiteTurn ? "White" : "Black") + "'s turn. Enter your move (e.g., e2 e4):");
            String move = scanner.nextLine();
            String[] parts = move.split(" ");
            if (parts.length != 2) {
                System.out.println("Invalid move format. Please try again.");
                continue;
            }
            String from = parts[0];
            String to = parts[1];

            // Validate the move and update the board
            if (isValidMove(chessBoard, from, to, isWhiteTurn)) {
                makeMove(chessBoard, from, to);
                ChessRunner.printChessBoard(chessBoard);
                if (isCheckmate(chessBoard, !isWhiteTurn)) {
                    System.out.println((isWhiteTurn ? "White" : "Black") + " wins!");
                    break;
                }
                if (isDraw(chessBoard)) {
                    System.out.println("The game is a draw!");
                    break;
                }
                isWhiteTurn = !isWhiteTurn; // Switch turns
            } else {
                System.out.println("Invalid move. Please try again.");
            }
        }
    }

    static int[] parsePosition(String pos) {
        int col = pos.charAt(0) - 'a';   // a-h -> 0-7
        int row = 8 - (pos.charAt(1) - '0'); // 1-8 -> 7-0
        return new int[]{row, col};
    }

    static boolean isWhite(char piece) {
        return Character.isUpperCase(piece);
    }

    static boolean isBlack(char piece) {
        return Character.isLowerCase(piece);
    }

    static boolean isOpponent(char p1, char p2) {
        return (isWhite(p1) && isBlack(p2)) || (isBlack(p1) && isWhite(p2));
    }

    public static boolean isValidMove(char[][] board, String from, String to, boolean isWhiteTurn) {
        int[] f = parsePosition(from);
        int[] t = parsePosition(to);

        int fr = f[0], fc = f[1];
        int tr = t[0], tc = t[1];

        if (fr < 0 || fr >= 8 || fc < 0 || fc >= 8 ||
                tr < 0 || tr >= 8 || tc < 0 || tc >= 8) return false;

        char piece = board[fr][fc];
        char target = board[tr][tc];

        if (piece == '.') return false;

        if (isWhiteTurn && !isWhite(piece)) return false;
        if (!isWhiteTurn && !isBlack(piece)) return false;

        if (target != '.' && !isOpponent(piece, target)) return false;

        int dr = tr - fr;
        int dc = tc - fc;

        switch (Character.toLowerCase(piece)) {

            case 'p': // Pawn
                int dir = isWhite(piece) ? -1 : 1;

                // Move forward
                if (dc == 0 && target == '.') {
                    if (dr == dir) return true;

                    // First move double step
                    if ((isWhite(piece) && fr == 6 || isBlack(piece) && fr == 1) && dr == 2 * dir
                            && board[fr + dir][fc] == '.') return true;
                }

                // Capture
                if (Math.abs(dc) == 1 && dr == dir && target != '.' && isOpponent(piece, target))
                    return true;

                return false;

            case 'r': // Rook
                return (dr == 0 || dc == 0) && isPathClear(board, fr, fc, tr, tc);

            case 'n': // Knight
                return (Math.abs(dr) == 2 && Math.abs(dc) == 1) ||
                        (Math.abs(dr) == 1 && Math.abs(dc) == 2);

            case 'b': // Bishop
                return Math.abs(dr) == Math.abs(dc) && isPathClear(board, fr, fc, tr, tc);

            case 'q': // Queen
                return ((dr == 0 || dc == 0) || Math.abs(dr) == Math.abs(dc))
                        && isPathClear(board, fr, fc, tr, tc);

            case 'k': // King
                return Math.abs(dr) <= 1 && Math.abs(dc) <= 1;

            default:
                return false;
        }
    }

    static boolean isPathClear(char[][] board, int fr, int fc, int tr, int tc) {
        int dr = Integer.compare(tr, fr);
        int dc = Integer.compare(tc, fc);

        int r = fr + dr, c = fc + dc;

        while (r != tr || c != tc) {
            if (board[r][c] != '.') return false;
            r += dr;
            c += dc;
        }
        return true;
    }

    public static void makeMove(char[][] board, String from, String to) {
        int[] f = parsePosition(from);
        int[] t = parsePosition(to);

        board[t[0]][t[1]] = board[f[0]][f[1]];
        board[f[0]][f[1]] = '.';
    }


    public static boolean isCheckmate(char[][] board, boolean isWhiteTurn) {
        if (!isKingInCheck(board, isWhiteTurn)) return false;

        // Try all moves to escape
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {

                char piece = board[i][j];
                if (piece == '.') continue;

                if (isWhiteTurn && !isWhite(piece)) continue;
                if (!isWhiteTurn && !isBlack(piece)) continue;

                for (int r = 0; r < 8; r++) {
                    for (int c = 0; c < 8; c++) {

                        char target = board[r][c];
                        if (target != '.' && !isOpponent(piece, target)) continue;

                        String from = "" + (char)('a' + j) + (8 - i);
                        String to = "" + (char)('a' + c) + (8 - r);

                        if (isValidMove(board, from, to, isWhiteTurn)) {
                            char temp = board[r][c];

                            board[r][c] = piece;
                            board[i][j] = '.';

                            boolean stillCheck = isKingInCheck(board, isWhiteTurn);

                            // undo
                            board[i][j] = piece;
                            board[r][c] = temp;

                            if (!stillCheck) return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    static boolean isKingInCheck(char[][] board, boolean isWhiteTurn) {
        char king = isWhiteTurn ? 'K' : 'k';

        int kr = -1, kc = -1;

        for (int i = 0; i < 8; i++)
            for (int j = 0; j < 8; j++)
                if (board[i][j] == king) {
                    kr = i; kc = j;
                }

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {

                char piece = board[i][j];
                if (piece == '.') continue;

                if (isWhiteTurn && isWhite(piece)) continue;
                if (!isWhiteTurn && isBlack(piece)) continue;

                String from = "" + (char)('a' + j) + (8 - i);
                String to = "" + (char)('a' + kc) + (8 - kr);

                if (isValidMove(board, from, to, !isWhiteTurn)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isDraw(char[][] board) {
        // Simple: only kings left
        int pieces = 0;

        for (int i = 0; i < 8; i++)
            for (int j = 0; j < 8; j++)
                if (board[i][j] != '.') pieces++;

        return pieces == 2; // King vs King
    }

}
