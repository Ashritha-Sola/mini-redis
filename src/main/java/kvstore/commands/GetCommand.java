package kvstore.commands;

import kvstore.storage.KeyValueStore;
import java.io.BufferedWriter;
import java.io.IOException;

public class GetCommand implements Command {

    @Override
    public void execute(String[] args, BufferedWriter writer) throws IOException {

        if (args.length < 2) {
            writer.write("-ERR wrong number of arguments\r\n");
            return;
        }

        String value = KeyValueStore.get(args[1]);

        if (value == null) {
            writer.write("$-1\r\n");
        } else {
            writer.write(value + "\r\n");
        }
    }
}