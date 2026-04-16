package random;

import java.util.Arrays;

public class Random1 {
    public static void main(String[] args) {
        String str = """
                10001, 17.0.2, Linux ARM 64 RPM Package, RPM Package, x64, linux, JDK, rpm, jdk-17.0.2_linux-aarch64_bin.rpm, Completed,3234324234, d6c29dcd992a1198659e487210dc83955ec490b49ad294f334f7b48ad6677fd5, d16fb36f0911f878998c136191af705q
                10002, 17.0.2, Linux ARM 64 Compressed Archive, Compressed Archive, x64, linux, JDK, tar.gz, jdk-17.0.2_linux-aarch64_bin.tar.gz,Completed, 3234324534, d6c29dcd992a1198659e487210dc83955ec490b49ad294f334f7b48ad6677pet, d16fb36f0911f878998c136191af715t
                10003, 17.0.2, Windows x64 Installer, Installer, x64, windows, JRE, exe, jdk-17.0.3_windows-x64_bin.exe,Completed, 159936728, d6c29dcd992a1198659e487210dc83955ec490b49ad294f334f7b48ad6677get, d16fb36f0911f878998c136191af715t
                10004, 11.0.11, Linux ARM 64 RPM Package, RPM Package, x64, linux, JDK, rpm, jdk-11.0.1_linux-aarch64_bin.rpm, Completed,3234324234, d6c29dcd992a1198659e487210dc83955ec490b49ad294f334f7b48ad6677f5d, d16fb36f0911f878998c136191af705q
                10005, 11.0.11, Linux ARM 64 Compressed Archive, Compressed Archive, x64, linux, JDK, tar.gz, jdk-11.0.11_linux-aarch64_bin.tar.gz,Completed, 3234324534, d6c29dcd992a1198659e487210dc83955ec490b49ad294f334f7b48ad6677efl, d16fb36f0911f878998c136191af715t
                10006, 18, Windows x64 Installer, Installer, x64, windows, JRE, exe, jdk-18_windows-x64_bin.exe,Completed, 159936728, d6c29dcd992a1198659e487210dc83955ec490b49ad294f334f7b48ad6677egt, d16fb36f0911f878998c136191af715t
                10007, 1.8.0_331, Windows x64 Installer, Installer, x64, windows, JRE, exe, jdk-8u331_windows-x64_bin.exe,Completed, 159936728, d6c29dcd992a1198659e487210dc83955ec490b49ad294f334f7b48ad6677fet, d16fb36f0911f878998c136191af715t
                10008, 1.8.0_333, Windows x64 Installer, Installer, x64, windows, JRE, exe, jdk-8u331_windows-x64_bin.exe,Completed, 159936728, d6c29dcd992a1198659e487210dc83955ec490b49ad294f334f7b48ad6677fet, d16fb36f0911f878998c136191af715t
                10009, 1.8.0_333, Windows x64 Installer, Installer, x64, windows, JRE, exe, jdk-8u333_windows-x64_bin.exe,Completed, 159936728,d6c29dcd992a1198659e487210dc83955ec490b49ad294f334f7b48ad6677egt, d16fb36f0911f878998c136191af715t
                10010, 11.0.50, Windows x64 Installer, Installer, x64, windows, JRE, exe, jdk-11.0.50_windows-x64_bin.exe,Completed, 159936728,d6c29dcd992a1198659e487210dc83955ec490b49ad294f334f7b48ad6677eet, d16fb36f0911f878998c136191af715t
                10011, 1.8.0_331, Windows x64 Compressed Archive, Compressed Archive, x64, windows, SERVER_JRE, tar.gz, server-jre-8u331-windows-x64.tar.gz,Completed, 159936728, d6c29dcd992a1198659e487210dc83955ec490b49ad294f334f7b48ad6677fet, d16fb36f0911f878998c136191af715t
                10012, 1.8.0_333, Windows x64 Compressed Archive, Compressed Archive, x64, windows, SERVER_JRE, tar.gz, server-jre-8u331-windows-x64.tar.gz,Completed, 159936728, d6c29dcd992a1198659e487210dc83955ec490b49ad294f334f7b48ad6677fet, d16fb36f0911f878998c136191af715t
                10013, 14.0.2, Windows x64 Compressed Archive, Compressed Archive, x64, windows, JDK, tar.gz, jdk-14.0.2_windows-x64_bin,Completed, 159936728, d6c29dcd992a1198659e487210dc83955ec490b49ad294f334f7b48ad6677fet, d16fb36f0911f878998c136191af715t
                """;

        System.out.println(str);

        Arrays.stream(str.split("\n"))
                .forEach(line -> System.out.println(" " + line.split(",").length));
    }
}
