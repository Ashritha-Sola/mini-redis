package kvstore.commands;

import kvstore.storage.PubSubManager;
import java.io.BufferedWriter;
import java.io.IOException;

public class SubscribeCommand implements Command {

    @Override
    public void execute(String[] args, BufferedWriter writer) throws IOException {

        if (args.length < 2) {
            writer.write("-ERR wrong number of arguments\r\n");
            return;
        }

        String channel = args[1];

        PubSubManager.subscribe(channel, writer);

        writer.write("+SUBSCRIBED " + channel + "\r\n");
    }
}