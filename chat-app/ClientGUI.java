import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;

public class ClientGUI extends JFrame {
    private JTextArea chatArea;
    private JTextField messageField;
    private JTextField usernameField;
    private JButton connectButton;
    private JButton sendButton;
    private JTextField serverField;
    private JTextField portField;
    private Socket socket;
    private BufferedReader serverReader;
    private PrintWriter writer;
    private boolean connected = false;
    private String username;

    public ClientGUI() {
        setTitle("Chat Application");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);

        createUI();
    }

    private void createUI() {
        // Top panel for connection settings
        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(new JLabel("Server:"));
        serverField = new JTextField("localhost", 10);
        topPanel.add(serverField);
        
        topPanel.add(new JLabel("Port:"));
        portField = new JTextField("5000", 5);
        topPanel.add(portField);
        
        topPanel.add(new JLabel("Username:"));
        usernameField = new JTextField(10);
        topPanel.add(usernameField);
        
        connectButton = new JButton("Connect");
        connectButton.addActionListener(e -> toggleConnection());
        topPanel.add(connectButton);
        
        add(topPanel, BorderLayout.NORTH);

        // Chat area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        chatArea.setBackground(new Color(245, 245, 245));
        JScrollPane scrollPane = new JScrollPane(chatArea);
        add(scrollPane, BorderLayout.CENTER);

        // Bottom panel for message input
        JPanel bottomPanel = new JPanel(new BorderLayout());
        messageField = new JTextField();
        messageField.setEnabled(false);
        messageField.addActionListener(e -> sendMessage());
        
        sendButton = new JButton("Send");
        sendButton.setEnabled(false);
        sendButton.addActionListener(e -> sendMessage());
        
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.add(messageField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        bottomPanel.add(inputPanel, BorderLayout.CENTER);
        
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void toggleConnection() {
        if (!connected) {
            connect();
        } else {
            disconnect();
        }
    }

    private void connect() {
        String server = serverField.getText().trim();
        String portText = portField.getText().trim();
        username = usernameField.getText().trim();

        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a username!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int port;
        try {
            port = Integer.parseInt(portText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid port number!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            appendToChat("Connecting to " + server + ":" + port + "...");
            socket = new Socket(server, port);
            serverReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            writer = new PrintWriter(socket.getOutputStream(), true);

            // Send username
            writer.println(username);

            connected = true;
            connectButton.setText("Disconnect");
            connectButton.setBackground(new Color(220, 53, 69));
            messageField.setEnabled(true);
            sendButton.setEnabled(true);
            serverField.setEnabled(false);
            portField.setEnabled(false);
            usernameField.setEnabled(false);

            // Start thread to receive messages
            new Thread(() -> {
                try {
                    String message;
                    while (connected && (message = serverReader.readLine()) != null) {
                        final String msg = message;
                        SwingUtilities.invokeLater(() -> appendToChat(msg));
                    }
                } catch (IOException e) {
                    if (connected) {
                        SwingUtilities.invokeLater(() -> {
                            appendToChat("Connection lost!");
                            disconnect();
                        });
                    }
                }
            }).start();

            // Read welcome messages
            SwingUtilities.invokeLater(() -> {
                try {
                    String welcome = serverReader.readLine();
                    if (welcome != null) {
                        appendToChat(welcome);
                    }
                    String instructions = serverReader.readLine();
                    if (instructions != null) {
                        appendToChat(instructions);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });

        } catch (ConnectException e) {
            JOptionPane.showMessageDialog(this, "Could not connect to server!\nMake sure the server is running.", 
                "Connection Error", JOptionPane.ERROR_MESSAGE);
            appendToChat("Connection failed!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
            appendToChat("Connection error: " + e.getMessage());
        }
    }

    private void disconnect() {
        connected = false;
        if (writer != null) {
            writer.println("/quit");
        }
        
        try {
            if (serverReader != null) serverReader.close();
            if (writer != null) writer.close();
            if (socket != null && !socket.isClosed()) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        connectButton.setText("Connect");
        connectButton.setBackground(UIManager.getColor("Button.background"));
        messageField.setEnabled(false);
        sendButton.setEnabled(false);
        serverField.setEnabled(true);
        portField.setEnabled(true);
        usernameField.setEnabled(true);
        
        appendToChat("Disconnected from server.");
    }

    private void sendMessage() {
        String message = messageField.getText().trim();
        if (!message.isEmpty() && connected) {
            writer.println(message);
            messageField.setText("");
        }
    }

    private void appendToChat(String message) {
        chatArea.append(message + "\n");
        chatArea.setCaretPosition(chatArea.getDocument().getLength());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new ClientGUI().setVisible(true);
        });
    }
}

