package classloader;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;

public class URLClassLoaderTest {

    public static void main(String[] args) {
        File file = new File("/Users/ahomchow/codebase/personal/Misc");
        URLClassLoader classLoader = null;

        try {
            classLoader = new URLClassLoader(new URL[]{file.toURI().toURL()});
            var targetClass = classLoader.loadClass("network.Hostname");
            System.out.println(targetClass.getDeclaredFields());
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
