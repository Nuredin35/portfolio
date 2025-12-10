# Java Chat Application

A multi-client chat application built with Java sockets, supporting real-time messaging between multiple clients.

## Features

- ✅ Multi-client support - Multiple users can chat simultaneously
- ✅ Username identification - Each client has a unique username
- ✅ Real-time messaging - Instant message broadcasting
- ✅ Timestamped messages - All messages include timestamps
- ✅ Graceful disconnect handling - Proper cleanup when clients leave
- ✅ Server status messages - Join/leave notifications
- ✅ Error handling - Robust error handling and recovery
- ✅ Clean shutdown - Graceful server shutdown

## How to Run

### Prerequisites
- Java JDK 8 or higher installed
- Terminal/Command Prompt access

### Quick Start (Windows)

**Using Batch Scripts (Easiest):**

1. **Start the Server:**
   - Double-click `run-server.bat` or run it from command prompt

2. **Start Clients:**
   - **Console Client:** Double-click `run-client.bat`
   - **GUI Client:** Double-click `run-client-gui.bat` (Recommended!)

### Manual Compilation and Running

#### Running the Server

1. Compile the server:
```bash
javac Server.java
```

2. Run the server:
```bash
java Server
```

The server will start on port 5000 by default.

#### Running the Client (Console Version)

1. Compile the client:
```bash
javac Client.java
```

2. Run the client (default connects to localhost:5000):
```bash
java Client
```

3. Or specify custom server address and port:
```bash
java Client <server-address> <port>
```

Example:
```bash
java Client localhost 5000
java Client 192.168.1.100 5000
```

#### Running the Client (GUI Version - Recommended)

1. Compile the GUI client:
```bash
javac ClientGUI.java
```

2. Run the GUI client:
```bash
java ClientGUI
```

The GUI version provides a user-friendly interface with:
- Connection settings panel
- Chat message area
- Message input field
- Connect/Disconnect button
- Visual feedback for connection status

## Usage

1. Start the server first
2. Run multiple client instances to simulate multiple users
3. When a client connects, enter a username
4. Type messages and press Enter to send
5. Type `/quit` to disconnect gracefully

## Example Session

**Server Output:**
```
╔═══════════════════════════════════════╗
║     Chat Server Started Successfully ║
╚═══════════════════════════════════════╝
Server listening on port 5000
Waiting for clients...

Client #1 connected as: Alice
Active clients: 1
[14:30:15] SERVER: Alice joined the chat
[14:30:20] Alice: Hello everyone!
```

**Client Output:**
```
╔═══════════════════════════════════════╗
║        Chat Client Application        ║
╚═══════════════════════════════════════╝
Connecting to server at localhost:5000...
Connected to server successfully!

Please enter your username:
Username: Alice
Welcome to the chat, Alice!
Type your messages below. Type '/quit' to exit.

[14:30:20] Alice: Hello everyone!
[14:30:25] Bob: Hi Alice!
```

## Commands

- `/quit` - Disconnect from the server gracefully

## Architecture

- **Server.java** - Handles multiple client connections, message broadcasting, and client management
- **Client.java** - Console-based client that connects to server, sends/receives messages
- **ClientGUI.java** - GUI-based client with Swing interface for better user experience
- **Batch Scripts** - Helper scripts for Windows users to easily compile and run the application

## Files Included

- `Server.java` - Main server application
- `Client.java` - Console-based client application
- `ClientGUI.java` - GUI-based client application (Swing)
- `run-server.bat` - Windows script to compile and run server
- `run-client.bat` - Windows script to compile and run console client
- `run-client-gui.bat` - Windows script to compile and run GUI client
- `compile-all.bat` - Windows script to compile all Java files
- `README.md` - This documentation file

## Improvements Made

1. **Username Support** - Each client must provide a username
2. **Better Error Handling** - Proper exception handling and recovery
3. **Client Disconnect Handling** - Removes disconnected clients and notifies others
4. **Message Formatting** - Timestamps and formatted messages
5. **Server Status Messages** - Join/leave notifications
6. **Thread Safety** - Synchronized methods for client list management
7. **Graceful Shutdown** - Clean disconnection and resource cleanup
8. **Connection Status** - Tracks client connection state

## Future Enhancements

- Private messaging between specific users
- Chat rooms/channels
- File sharing
- Message history
- GUI interface (Swing/JavaFX)
- Encryption for secure messaging
- User authentication

