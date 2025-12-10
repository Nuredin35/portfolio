import java.io.*;
import java.net.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Server {
    private static ArrayList<ClientHandler> clients = new ArrayList<>();
    private static int clientIdCounter = 1;
    private static final int PORT = 5000;
    private static ServerSocket serverSocket;
    private static boolean isRunning = true;

    public static void main(String[] args) {
        try {
            serverSocket = new ServerSocket(PORT);
            System.out.println("╔═══════════════════════════════════════╗");
            System.out.println("║     Chat Server Started Successfully ║");
            System.out.println("╚═══════════════════════════════════════╝");
            System.out.println("Server listening on port " + PORT);
            System.out.println("Waiting for clients...\n");

            // Shutdown hook for graceful shutdown
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                System.out.println("\nShutting down server...");
                isRunning = false;
                broadcastToAll("SERVER", "Server is shutting down. Goodbye!");
                try {
                    if (serverSocket != null && !serverSocket.isClosed()) {
                        serverSocket.close();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }));

            while (isRunning) {
                try {
                    Socket clientSocket = serverSocket.accept();
                    ClientHandler clientHandler = new ClientHandler(clientSocket, clientIdCounter++);
                    clients.add(clientHandler);
                    new Thread(clientHandler).start();
                } catch (SocketException e) {
                    if (isRunning) {
                        System.out.println("Server socket closed.");
                    }
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("Error starting server: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeServer();
        }
    }

    public static synchronized void broadcast(String message, String sender, ClientHandler senderHandler) {
        String formattedMessage = formatMessage(sender, message);
        System.out.println(formattedMessage);
        
        ArrayList<ClientHandler> clientsCopy;
        synchronized (clients) {
            clientsCopy = new ArrayList<>(clients);
        }
        
        for (ClientHandler client : clientsCopy) {
            if (client != senderHandler && client.isConnected()) {
                client.sendMessage(formattedMessage);
            }
        }
    }

    public static synchronized void broadcastToAll(String sender, String message) {
        String formattedMessage = formatMessage(sender, message);
        System.out.println(formattedMessage);
        
        ArrayList<ClientHandler> clientsCopy;
        synchronized (clients) {
            clientsCopy = new ArrayList<>(clients);
        }
        
        for (ClientHandler client : clientsCopy) {
            if (client.isConnected()) {
                client.sendMessage(formattedMessage);
            }
        }
    }

    public static synchronized void removeClient(ClientHandler client) {
        clients.remove(client);
        System.out.println("Client '" + client.getUsername() + "' disconnected. Active clients: " + clients.size());
        if (clients.size() > 0) {
            broadcastToAll("SERVER", client.getUsername() + " left the chat");
        }
    }

    public static synchronized int getClientCount() {
        return clients.size();
    }

    private static String formatMessage(String sender, String message) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        String timestamp = now.format(formatter);
        return "[" + timestamp + "] " + sender + ": " + message;
    }

    private static void closeServer() {
        try {
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class ClientHandler implements Runnable {
    private Socket clientSocket;
    private BufferedReader reader;
    private PrintWriter writer;
    private String username;
    private int clientId;
    private boolean connected = true;

    public ClientHandler(Socket socket, int id) {
        this.clientSocket = socket;
        this.clientId = id;
    }

    @Override
    public void run() {
        try {
            reader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            writer = new PrintWriter(clientSocket.getOutputStream(), true);

            // Request username
            writer.println("Please enter your username:");
            username = reader.readLine();
            
            if (username == null || username.trim().isEmpty()) {
                username = "User" + clientId;
            } else {
                username = username.trim();
            }

            System.out.println("Client #" + clientId + " connected as: " + username);
            System.out.println("Active clients: " + Server.getClientCount());
            
            writer.println("Welcome to the chat, " + username + "!");
            writer.println("Type your messages below. Type '/quit' to exit.\n");
            
            Server.broadcastToAll("SERVER", username + " joined the chat");

            String message;
            while (connected && (message = reader.readLine()) != null) {
                if (message.trim().equalsIgnoreCase("/quit")) {
                    writer.println("Goodbye!");
                    break;
                }
                
                if (!message.trim().isEmpty()) {
                    Server.broadcast(message, username, this);
                }
            }
        } catch (SocketException e) {
            System.out.println("Client #" + clientId + " disconnected unexpectedly");
        } catch (IOException e) {
            if (connected) {
                System.out.println("Error handling client #" + clientId + ": " + e.getMessage());
            }
        } finally {
            disconnect();
        }
    }

    public void sendMessage(String message) {
        if (connected && writer != null) {
            writer.println(message);
        }
    }

    public void disconnect() {
        connected = false;
        Server.removeClient(this);
        try {
            if (reader != null) reader.close();
            if (writer != null) writer.close();
            if (clientSocket != null && !clientSocket.isClosed()) {
                clientSocket.close();
            }
        } catch (IOException e) {
            System.out.println("Error closing client connection: " + e.getMessage());
        }
    }

    public String getUsername() {
        return username != null ? username : "User" + clientId;
    }

    public boolean isConnected() {
        return connected;
    }
}

