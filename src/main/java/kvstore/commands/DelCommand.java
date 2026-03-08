package kvstore.commands;

import kvstore.storage.KeyValueStore;
import kvstore.replication.ReplicationManager;

import java.io.BufferedWriter;
import java.io.IOException;

public class DelCommand implements Command {

    @Override
    public void execute(String[] args, BufferedWriter writer) throws IOException {

        if (args.length < 2) {

            writer.write("-ERR wrong number of arguments\r\n");
            return;

        }

        boolean removed = KeyValueStore.del(args[1]);

        ReplicationManager.replicate(String.join(" ", args));

        writer.write(":" + (removed ? 1 : 0) + "\r\n");
    }
}