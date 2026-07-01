
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Socketclient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);
            System.out.println("Connected to server.");

            // Get number from user
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int number = scanner.nextInt();

            // Send number to server
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            bw.write(number + "\n");
            bw.flush();

            // Read factorial from server
            BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            long response = Integer.parseInt(br.readLine());
            System.out.println("Factorial received from server: " + response);

            // Close resources
            bw.close();
            br.close();
            socket.close();
            scanner.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
