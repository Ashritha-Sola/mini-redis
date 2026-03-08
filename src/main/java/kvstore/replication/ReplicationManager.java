package kvstore.replication;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

public class ReplicationManager {

    private static final CopyOnWriteArrayList<BufferedWriter> replicas =
            new CopyOnWriteArrayList<>();

    public static void registerReplica(BufferedWriter writer) {

        replicas.add(writer);

        System.out.println("Replica registered. Total replicas: " + replicas.size());
    }

    public static void replicate(String command) {

        for (BufferedWriter writer : replicas) {

            try {

                writer.write(command + "\r\n");
                writer.flush();

            } catch (IOException e) {

                replicas.remove(writer);

            }
        }
    }
}