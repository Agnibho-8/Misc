package dsa;

public class LC2982 {

    public static void main(String[] args) {
        LC2982 lc = new LC2982();
        int result = lc.maximumLength("aaaa");
        System.out.println(result);
    }

    public int maximumLength(String s) {
        int l = 1, r = s.length();
        int maxLen = -1;

        while (l <= r ) {
            int mid = l + (r - l)/2;
            if(isFeasible(s, mid)) {
                maxLen = mid;
                l = mid + 1;
            }else {
                r = mid - 1;
            }
        }
        return maxLen;
    }

    private boolean isFeasible(String s, int len) {
        int[] freq = new int[26];
        int i = 0;
        while (i < s.length()) {
            int j = i + 1;
            while (j < s.length() && s.charAt(i) == s.charAt(j)) {
                j ++;
            }

            int runSize = j - i;

            freq[s.charAt(i) - 'a'] += Math.max(0, runSize - len + 1);
            if (freq[s.charAt(i) - 'a'] >= 3) {
                return true;
            }
            i = j;
        }

        return false;
    }
}