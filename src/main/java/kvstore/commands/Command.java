package kvstore.commands;

import java.io.BufferedWriter;
import java.io.IOException;

public interface Command {
    void execute(String[] args, BufferedWriter writer) throws IOException;
}