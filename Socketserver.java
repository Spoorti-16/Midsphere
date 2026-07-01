
import java.io.*;
import java.net.*;

public class Socketserver {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server is running... Waiting for client connection...");

            Socket socket = serverSocket.accept();
            System.out.println("Client connected.");

            // Reading number from client
            BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            int number = Integer.parseInt(br.readLine());
            System.out.println("Received number: " + number);

            // Calculate factorial
            long factorial = 1;
            for (int i = 1; i <= number; i++) {
                factorial *= i;
            }

            // Send factorial result to client
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            bw.write(factorial + "\n");
            bw.flush();
            System.out.println("Sent factorial: " + factorial);

            // Close resources
            br.close();
            bw.close();
            socket.close();
            serverSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}