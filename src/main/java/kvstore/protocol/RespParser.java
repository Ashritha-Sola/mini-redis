package kvstore.protocol;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RespParser {

    public static String[] parse(BufferedReader reader) throws IOException {

        String line = reader.readLine();

        if (line == null) return null;

        // fallback for plain text commands
        if (!line.startsWith("*")) {
            return line.split(" ");
        }

        int argCount = Integer.parseInt(line.substring(1));

        List<String> args = new ArrayList<>();

        for (int i = 0; i < argCount; i++) {

            String lenLine = reader.readLine(); // $3
            int length = Integer.parseInt(lenLine.substring(1));

            char[] buffer = new char[length];
            reader.read(buffer, 0, length);

            reader.readLine(); // consume \r\n

            args.add(new String(buffer));
        }

        return args.toArray(new String[0]);
    }
}