package kvstore.commands;

import kvstore.storage.KeyValueStore;
import kvstore.replication.ReplicationManager;

import java.io.BufferedWriter;
import java.io.IOException;

public class SetCommand implements Command {

    @Override
    public void execute(String[] args, BufferedWriter writer) throws IOException {

        if (args.length < 3) {

            writer.write("-ERR wrong number of arguments\r\n");
            return;

        }

        String key = args[1];
        String value = args[2];

        if (args.length == 5 && args[3].equalsIgnoreCase("EX")) {

            int seconds = Integer.parseInt(args[4]);
            KeyValueStore.set(key, value, seconds);

        } else {

            KeyValueStore.set(key, value);

        }

        ReplicationManager.replicate(String.join(" ", args));

        writer.write("+OK\r\n");
    }
}