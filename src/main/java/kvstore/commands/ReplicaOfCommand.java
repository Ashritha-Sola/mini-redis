package kvstore.commands;

import kvstore.replication.ReplicationManager;

import java.io.BufferedWriter;
import java.io.IOException;

public class ReplicaOfCommand implements Command {

    @Override
    public void execute(String[] args, BufferedWriter writer) throws IOException {

        ReplicationManager.registerReplica(writer);

        writer.write("+OK REPLICA REGISTERED\r\n");
    }
}