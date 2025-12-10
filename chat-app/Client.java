import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    private static Socket socket;
    private static BufferedReader serverReader;
    private static PrintWriter writer;
    private static Scanner userInput;
    private static boolean connected = true;
    private static String username;

    public static void main(String[] args) {
        String serverAddress = "localhost";
        int port = 5000;

        // Allow custom server address and port
        if (args.length >= 1) {
            serverAddress = args[0];
        }
        if (args.length >= 2) {
            try {
                port = Integer.parseInt(args[1]);
            } catch (NumberFormatException e) {
                System.out.println("Invalid port number. Using default port 5000.");
            }
        }

        try {
            System.out.println("╔═══════════════════════════════════════╗");
            System.out.println("║        Chat Client Application        ║");
            System.out.println("╚═══════════════════════════════════════╝");
            System.out.println("Connecting to server at " + serverAddress + ":" + port + "...");

            socket = new Socket(serverAddress, port);
            serverReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            writer = new PrintWriter(socket.getOutputStream(), true);
            userInput = new Scanner(System.in);

            System.out.println("Connected to server successfully!\n");

            // Start thread to listen for server messages
            Thread receiveThread = new Thread(() -> {
                try {
                    String message;
                    while (connected && (message = serverReader.readLine()) != null) {
                        System.out.println(message);
                        
                        // Check if server is asking for username
                        if (message.contains("Please enter your username:")) {
                            System.out.print("Username: ");
                            String input = userInput.nextLine();
                            writer.println(input);
                            username = input.trim();
                        }
                    }
                } catch (SocketException e) {
                    if (connected) {
                        System.out.println("\nConnection to server lost.");
                    }
                } catch (IOException e) {
                    if (connected) {
                        System.out.println("\nError receiving message: " + e.getMessage());
                    }
                } finally {
                    connected = false;
                }
            });

            receiveThread.start();

            // Read welcome message
            String welcomeMsg = serverReader.readLine();
            if (welcomeMsg != null) {
                System.out.println(welcomeMsg);
            }
            
            String instructions = serverReader.readLine();
            if (instructions != null) {
                System.out.println(instructions);
            }

            // Main loop for sending messages
            while (connected) {
                if (userInput.hasNextLine()) {
                    String message = userInput.nextLine();
                    
                    if (!connected) {
                        break;
                    }
                    
                    if (message.trim().equalsIgnoreCase("/quit")) {
                        writer.println("/quit");
                        System.out.println("Disconnecting from server...");
                        break;
                    }
                    
                    if (!message.trim().isEmpty()) {
                        writer.println(message);
                    }
                }
            }

        } catch (ConnectException e) {
            System.out.println("Error: Could not connect to server at " + serverAddress + ":" + port);
            System.out.println("Make sure the server is running!");
        } catch (UnknownHostException e) {
            System.out.println("Error: Unknown host '" + serverAddress + "'");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            disconnect();
        }
    }

    private static void disconnect() {
        connected = false;
        try {
            if (userInput != null) {
                userInput.close();
            }
            if (serverReader != null) {
                serverReader.close();
            }
            if (writer != null) {
                writer.close();
            }
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
            System.out.println("Disconnected. Goodbye!");
        } catch (IOException e) {
            System.out.println("Error closing connection: " + e.getMessage());
        }
    }
}

