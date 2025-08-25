package com.webserver;

import java.io.*;
import java.net.*;
import java.time.LocalDateTime;

/**
 * SimpleWebServer - Your first HTTP server from scratch!
 *
 * This demonstrates:
 * 1. TCP Socket programming
 * 2. HTTP protocol basics
 * 3. Request/response handling
 */
public class SimpleWebServer {

    private final int port;
    private volatile boolean running = false;

    public SimpleWebServer(int port) {
        this.port = port;
    }

    public void start() {
        running = true;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("🚀 Simple Web Server started on http://localhost:" + port);
            System.out.println("📝 Try opening: http://localhost:" + port + " in your browser");
            System.out.println("⏹️  Press Ctrl+C to stop\n");

            while (running) {
                // Accept incoming connections
                Socket clientSocket = serverSocket.accept();

                // Handle each request (single-threaded for now)
                handleRequest(clientSocket);
            }

        } catch (IOException e) {
            System.err.println("❌ Server error: " + e.getMessage());
        }
    }

    private void handleRequest(Socket clientSocket) {
        try (BufferedReader input = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream()));
             PrintWriter output = new PrintWriter(
                     clientSocket.getOutputStream(), true)) {

            // Read the HTTP request
            String requestLine = input.readLine();
            System.out.println("📨 Request: " + requestLine);

            // Skip the headers (simple approach)
            String line;
            while ((line = input.readLine()) != null && !line.isEmpty()) {
                // Skip headers for now
            }

            // Generate HTTP response
            String httpResponse = createHttpResponse();

            // Send response back to browser
            output.println(httpResponse);
            output.flush();

        } catch (IOException e) {
            System.err.println("❌ Error handling request: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                System.err.println("❌ Error closing socket: " + e.getMessage());
            }
        }
    }

    private String createHttpResponse() {
        // Get current time
        String currentTime = LocalDateTime.now().toString();

        // Create HTML content using String concatenation (simpler approach)
        String htmlContent = "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<head>\n" +
                "    <title>🚀 My First Web Server!</title>\n" +
                "    <style>\n" +
                "        body { \n" +
                "            font-family: Arial, sans-serif; \n" +
                "            margin: 40px; \n" +
                "            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);\n" +
                "            color: white;\n" +
                "        }\n" +
                "        .container { \n" +
                "            background: rgba(255,255,255,0.1); \n" +
                "            padding: 30px; \n" +
                "            border-radius: 15px; \n" +
                "            backdrop-filter: blur(10px);\n" +
                "        }\n" +
                "        h1 { color: #fff; text-align: center; }\n" +
                "        .info { background: rgba(255,255,255,0.2); padding: 15px; border-radius: 8px; margin: 20px 0; }\n" +
                "    </style>\n" +
                "</head>\n" +
                "<body>\n" +
                "    <div class=\"container\">\n" +
                "        <h1>🎉 Congratulations!</h1>\n" +
                "        <div class=\"info\">\n" +
                "            <h2>Your First Web Server is Running!</h2>\n" +
                "            <p><strong>Server Time:</strong> " + currentTime + "</p>\n" +
                "            <p><strong>Status:</strong> ✅ ACTIVE</p>\n" +
                "            <p><strong>Technology:</strong> Pure Java Socket Programming</p>\n" +
                "        </div>\n" +
                "        <div class=\"info\">\n" +
                "            <h3>🧠 What You Just Built:</h3>\n" +
                "            <ul>\n" +
                "                <li>✅ TCP Socket Server</li>\n" +
                "                <li>✅ HTTP Protocol Handler</li>\n" +
                "                <li>✅ Dynamic HTML Generation</li>\n" +
                "                <li>✅ Request/Response Cycle</li>\n" +
                "            </ul>\n" +
                "        </div>\n" +
                "        <div class=\"info\">\n" +
                "            <p><strong>🚀 Next:</strong> We'll add multi-threading, REST APIs, databases, and monitoring!</p>\n" +
                "        </div>\n" +
                "    </div>\n" +
                "</body>\n" +
                "</html>";

        // HTTP Response with proper headers
        return "HTTP/1.1 200 OK\r\n" +
                "Content-Type: text/html; charset=UTF-8\r\n" +
                "Content-Length: " + htmlContent.length() + "\r\n" +
                "Connection: close\r\n" +
                "\r\n" +
                htmlContent;
    }

    public void stop() {
        running = false;
    }
}
