package random;

public class Rndm5 {

    private static String MACOS_JAVA_DEFULT_PATH = "/Library/Java/JavaVirtualMachines/";
    public static void main(String[] args) {
        System.out.println(getJavaPath("jdk-11.0.17"));
        System.out.println(getJavaPathCustom("jdk-11.0.17"));
    }
    private static String getJavaPath(String version) {
        String macJavaPath = MACOS_JAVA_DEFULT_PATH;
        if (version.startsWith("jdk-1.8")) {
            macJavaPath += version;
        } else {
            macJavaPath += version.split("\\.")[0];
        }

        return macJavaPath += ".jdk";
    }

    private static String getJavaPathCustom(String version) {
        return MACOS_JAVA_DEFULT_PATH + version + ".jdk";
    }
}
