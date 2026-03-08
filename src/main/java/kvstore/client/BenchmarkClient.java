package kvstore.client;

import java.io.*;
import java.net.Socket;

public class BenchmarkClient {

    public static void main(String[] args) {

        int requests = 10000;
        String host = "localhost";
        int port = 6379;

        long start = System.currentTimeMillis();

        try (Socket socket = new Socket(host, port)) {

            BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(socket.getOutputStream()));

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            for (int i = 0; i < requests; i++) {

                writer.write("SET key" + i + " value" + i + "\r\n");
                writer.flush();

                reader.readLine();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        long end = System.currentTimeMillis();

        long time = end - start;

        System.out.println("Requests: " + requests);
        System.out.println("Time(ms): " + time);
        System.out.println("Requests/sec: " + (requests * 1000 / time));
    }
}