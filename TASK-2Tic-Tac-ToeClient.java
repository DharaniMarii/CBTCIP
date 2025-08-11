import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TicTacToeClient {
    private static final String SERVER = "localhost"; // Change to server IP if needed
    private static final int PORT = 5000;

    public static void main(String[] args) throws IOException {
        Socket socket = new Socket(SERVER, PORT);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Connected to the game server!");

        while (true) {
            String line;
            while (!(line = in.readLine()).equals("Your move (format: row col):")) {
                System.out.println(line);
            }

            System.out.print("Enter move: ");
            String move = scanner.nextLine();
            out.println(move);
        }
    }
}
