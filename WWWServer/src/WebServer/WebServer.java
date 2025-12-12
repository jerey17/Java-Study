package WebServer;

import java.net.ServerSocket;
import java.net.Socket;
public final class WebServer {

    public static void main(String argv[]) throws Exception {
        // Get the port number from the command line.
        if (argv.length != 1) {
            System.out.println("Usage: java WebServer <port_number>");
            return;
        }
        int port = Integer.parseInt(argv[0]);

        // Establish the listen socket using the port number.
        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("Web server is running on port " + port);

        // Process HTTP service requests in an infinite loop => while(true)
        while (true) {
            // Listen for a TCP connection request.
            Socket clientSocket = serverSocket.accept();
            System.out.println("Accepted connection from: " + clientSocket.getInetAddress());

            // Construct an object to process the HTTP request message.
            HttpRequest request = new HttpRequest(clientSocket);

            // Create a new thread to process the request and start the thread.
            Thread thread = new Thread(request);
            thread.start();
        }
    }
}
