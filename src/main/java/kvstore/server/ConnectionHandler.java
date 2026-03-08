package kvstore.server;

import java.io.*;
import java.net.Socket;

import kvstore.commands.Command;
import kvstore.commands.CommandParser;
import kvstore.protocol.RespParser;

public class ConnectionHandler implements Runnable {

    private Socket client;

    public ConnectionHandler(Socket client) {
        this.client = client;
    }

    @Override
    public void run() {

        try {

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(client.getInputStream()));

            BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(client.getOutputStream()));

            while (true) {

                String[] parts = RespParser.parse(reader);

                if (parts == null) {
                    break;
                }

                System.out.println("Received command: " + String.join(" ", parts));

                Command command = CommandParser.parse(parts[0]);

                if (command == null) {
                    writer.write("-ERR unknown command\r\n");
                } else {
                    command.execute(parts, writer);
                }

                writer.flush();
            }

        } catch (IOException e) {
            System.out.println("Client disconnected.");
        }
    }
}