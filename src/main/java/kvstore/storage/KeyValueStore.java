package kvstore.storage;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class KeyValueStore {

    private static final ConcurrentHashMap<String, String> store = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Long> expiry = new ConcurrentHashMap<>();

    public static Map<String, String> getStore() {
        return store;
    }

    public static void load(Map<String, String> data) {
        store.clear();
        store.putAll(data);
    }

    public static void set(String key, String value) {
        store.put(key, value);
        expiry.remove(key);
    }

    public static void set(String key, String value, int seconds) {
        store.put(key, value);
        expiry.put(key, System.currentTimeMillis() + (seconds * 1000L));
    }

    public static String get(String key) {

        if (expiry.containsKey(key)) {

            long expTime = expiry.get(key);

            if (System.currentTimeMillis() > expTime) {
                store.remove(key);
                expiry.remove(key);
                return null;
            }
        }

        return store.get(key);
    }

    public static boolean del(String key) {
        expiry.remove(key);
        return store.remove(key) != null;
    }
}