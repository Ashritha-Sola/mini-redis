package kvstore.commands;

import java.io.BufferedWriter;
import java.io.IOException;

public class PingCommand implements Command {

    @Override
    public void execute(String[] args, BufferedWriter writer) throws IOException {
        writer.write("+PONG\r\n");
    }
}