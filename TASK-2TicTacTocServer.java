import java.io.*;
import java.net.*;

public class TicTacToeServer {
    private static final int PORT = 5000;
    private static char[][] board = new char[3][3];
    private static BufferedReader[] in = new BufferedReader[2];
    private static PrintWriter[] out = new PrintWriter[2];

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(PORT);
        System.out.println("Server started. Waiting for players...");

        Socket[] players = new Socket[2];
        for (int i = 0; i < 2; i++) {
            players[i] = serverSocket.accept();
            in[i] = new BufferedReader(new InputStreamReader(players[i].getInputStream()));
            out[i] = new PrintWriter(players[i].getOutputStream(), true);
            out[i].println("WELCOME Player " + (i + 1));
        }

        initBoard();
        int currentPlayer = 0;

        while (true) {
            sendBoard();
            out[currentPlayer].println("Your move (format: row col):");
            String move = in[currentPlayer].readLine();
            if (move == null) break;

            String[] tokens = move.split(" ");
            int r = Integer.parseInt(tokens[0]);
            int c = Integer.parseInt(tokens[1]);

            if (board[r][c] == '-') {
                board[r][c] = (currentPlayer == 0) ? 'X' : 'O';
                if (checkWin()) {
                    sendBoard();
                    for (int i = 0; i < 2; i++) {
                        out[i].println("Player " + (currentPlayer + 1) + " wins!");
                    }
                    break;
                } else if (isDraw()) {
                    sendBoard();
                    for (int i = 0; i < 2; i++) {
                        out[i].println("Game is a draw!");
                    }
                    break;
                }
                currentPlayer = 1 - currentPlayer;
            } else {
                out[currentPlayer].println("Invalid move! Try again.");
            }
        }

        serverSocket.close();
    }

    private static void initBoard() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                board[r][c] = '-';
    }

    private static void sendBoard() {
        for (int i = 0; i < 2; i++) {
            out[i].println("BOARD:");
            for (int r = 0; r < 3; r++) {
                String row = "";
                for (int c = 0; c < 3; c++)
                    row += board[r][c] + " ";
                out[i].println(row.trim());
            }
        }
    }

    private static boolean checkWin() {
        for (int i = 0; i < 3; i++) {
            if (same(board[i][0], board[i][1], board[i][2]) ||
                same(board[0][i], board[1][i], board[2][i]))
                return true;
        }
        return same(board[0][0], board[1][1], board[2][2]) ||
               same(board[0][2], board[1][1], board[2][0]);
    }

    private static boolean same(char a, char b, char c) {
        return a != '-' && a == b && b == c;
    }

    private static boolean isDraw() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if (board[r][c] == '-') return false;
        return true;
    }
}
