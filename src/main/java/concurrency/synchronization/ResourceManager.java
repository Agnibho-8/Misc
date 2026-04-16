package concurrency.synchronization;

import java.util.HashMap;
import java.util.Map;

public class ResourceManager {
    private Map<String, String> resourceMap = new HashMap<>();

    public synchronized void reserve(String key, String resource) throws InterruptedException {
        // Reserve the resource
        for (int i = 0; i < 5; i++) {
            System.out.println("waiting before reserve...");
            Thread.sleep(1000);
        }
        resourceMap.put(key, resource);
    }

    public synchronized void release(String key) throws InterruptedException {
        // Release the resource
        for (int i = 0; i < 5; i++) {
            System.out.println("waiting before release...");
            Thread.sleep(1000);
        }
        resourceMap.remove(key);
    }
}
