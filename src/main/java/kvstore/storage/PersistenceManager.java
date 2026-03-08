package kvstore.storage;

import java.io.*;
import java.util.Map;

public class PersistenceManager {

    private static final String FILE_NAME = "dump.rdb";

    public static void save() {

        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            out.writeObject(KeyValueStore.getStore());

            System.out.println("Database snapshot saved.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static void load() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            Map<String, String> data = (Map<String, String>) in.readObject();

            KeyValueStore.load(data);

            System.out.println("Database snapshot loaded.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}