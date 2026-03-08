package kvstore.server;

import kvstore.config.ServerConfig;
import kvstore.util.Logger;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RedisServer {

    private final ExecutorService threadPool =
            Executors.newFixedThreadPool(ServerConfig.THREAD_POOL_SIZE);

    public void start() {

        try (ServerSocket serverSocket = new ServerSocket(ServerConfig.PORT)) {

            Logger.info("KV Database Server running on port " + ServerConfig.PORT);

            while (true) {

                Socket client = serverSocket.accept();

                Logger.info("Client connected: " + client.getInetAddress());

                ConnectionHandler handler = new ConnectionHandler(client);

                threadPool.submit(handler);

            }

        } catch (IOException e) {
            Logger.error("Server error: " + e.getMessage());
        }
    }
}