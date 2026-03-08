package kvstore.commands;

import java.util.HashMap;
import java.util.Map;

public class CommandParser {

    private static final Map<String, Command> registry = new HashMap<>();

    static {

        registry.put("PING", new PingCommand());
        registry.put("SET", new SetCommand());
        registry.put("GET", new GetCommand());
        registry.put("DEL", new DelCommand());
        registry.put("SUBSCRIBE", new SubscribeCommand());
        registry.put("PUBLISH", new PublishCommand());
        registry.put("REPLICAOF", new ReplicaOfCommand());

    }

    public static Command parse(String command) {

        if (command == null) {
            return null;
        }

        return registry.get(command.toUpperCase());
    }
}