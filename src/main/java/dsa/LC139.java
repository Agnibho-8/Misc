package dsa;

import java.util.*;

public class LC139 {
    public static void main(String[] args) {
        LC139 lc139 = new LC139();
        String s = "catanddog";
        List<String> dict = new ArrayList<>(List.of("cat","and", "dog"));
        System.out.println(lc139.wordBreak(s, dict));
    }

    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        return solve(s, dict, 0);
    }

    private boolean solve(String s, Set<String> dict, int start) {
        if (start == s.length()) {
            return true;
        }

        for (int end = start + 1; end <= s.length(); end++) {
            String prefix = s.substring(start, end);
            if (dict.contains(prefix) && solve(s, dict, end)) {
                return true;
            }
        }

        return false;
    }

    public boolean wordBreakDp(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet<>(wordDict);
        int n = s.length();

        boolean[] dp = new boolean[n + 1];
        dp[0] = true;

        for (int end = 1; end <= n; end++) {
            for (int start = 0; start < end; start++) {
                if (dp[start] && wordSet.contains(s.substring(start, end))) {
                    dp[end] = true;
                    break;
                }
            }
        }

        return dp[n];
    }
}