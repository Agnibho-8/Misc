package random;

import java.util.Map;

public class Rndm7 {
    static String regexPattern = "=\\'(.*\\');";
    public static void main(String[] args) {
        String script = """
                agent_manager_env_name='default!@#';
                computer_name='my-new-name';
                agent_manager_stream_name='ENVIRONMENT_DEFAULT';
                """;

        var map = Map.of("agent_manager_env_name", "test",
                "agent_manager_stream_name", "ahomchow",
                "computer_name", "ahomchow-ol8");

        System.out.println(replaceValues(script, map));
    }

    public static String replaceValues(String script, Map<String, String> values) {
        for (String key : values.keySet()) {
            String regex = key + regexPattern;
            String replacement = key + "=\"" + values.get(key) + "\";";

            script = script.replaceAll(regex, replacement);
        }
        return script;
    }
}
