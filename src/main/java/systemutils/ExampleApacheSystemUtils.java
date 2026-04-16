package systemutils;

import org.apache.commons.lang3.SystemUtils;

public class ExampleApacheSystemUtils {
    public static void main(String[] args) {
        System.out.println(SystemUtils.IS_OS_MAC);     //true
        System.out.println(SystemUtils.IS_OS_LINUX);    //false
        System.out.println(SystemUtils.IS_OS_WINDOWS);  //false
        System.out.println(SystemUtils.IS_OS_UNIX);   //true
    }
}
