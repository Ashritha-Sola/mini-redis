package kvstore;

import kvstore.config.ServerConfig;
import kvstore.server.RedisServer;
import kvstore.storage.PersistenceManager;
import kvstore.util.Logger;

public class Main {

    public static void main(String[] args) {

        Logger.info("Loading database snapshot...");

        PersistenceManager.load();

        RedisServer server = new RedisServer();

        new Thread(() -> {

            while (true) {

                try {
                    Thread.sleep(ServerConfig.SNAPSHOT_INTERVAL_MS);
                } catch (InterruptedException ignored) {
                }

                PersistenceManager.save();

            }

        }).start();

        server.start();

    }
}