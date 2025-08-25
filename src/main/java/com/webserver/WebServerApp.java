package com.webserver;

/**
 * WebServerApp - Main application entry point
 *
 * This is where your web server starts!
 */
public class WebServerApp {

    public static void main(String[] args) {
        System.out.println("🌟 Starting Simple Web Server...");

        // Use port 8080 (common development port)
        int port = 8080;

        // Handle command line arguments
        if (args.length > 0) {
            try {
                port = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.err.println("❌ Invalid port number: " + args[0]);
                System.err.println("💡 Usage: java WebServerApp [port]");
                return;
            }
        }

        // Create and start the server
        SimpleWebServer server = new SimpleWebServer(port);

        // Graceful shutdown when Ctrl+C is pressed
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\n🚨 Shutting down server...");
            server.stop();
        }));

        // Start the server (this will block until server stops)
        server.start();
    }
}
