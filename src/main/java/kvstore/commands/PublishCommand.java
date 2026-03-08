package kvstore.commands;

import kvstore.storage.PubSubManager;
import java.io.BufferedWriter;
import java.io.IOException;

public class PublishCommand implements Command {

    @Override
    public void execute(String[] args, BufferedWriter writer) throws IOException {

        if (args.length < 3) {
            writer.write("-ERR wrong number of arguments\r\n");
            return;
        }

        String channel = args[1];
        String message = args[2];

        int receivers = PubSubManager.publish(channel, message);

        writer.write(":" + receivers + "\r\n");
    }
}