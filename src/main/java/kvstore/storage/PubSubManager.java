package kvstore.storage;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class PubSubManager {

    private static final ConcurrentHashMap<String, CopyOnWriteArrayList<BufferedWriter>> channels =
            new ConcurrentHashMap<>();

    public static void subscribe(String channel, BufferedWriter writer) {

        channels.putIfAbsent(channel, new CopyOnWriteArrayList<>());

        channels.get(channel).add(writer);
    }

    public static int publish(String channel, String message) {

        if (!channels.containsKey(channel)) {
            return 0;
        }

        int receivers = 0;

        for (BufferedWriter writer : channels.get(channel)) {

            try {
                writer.write("message " + channel + " " + message + "\r\n");
                writer.flush();
                receivers++;
            } catch (IOException ignored) {
            }
        }

        return receivers;
    }
}