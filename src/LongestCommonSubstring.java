public class LongestCommonSubstring {

    public static int longestCommonSubstring(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        // DP table: dp[i][j] = length of longest common substring ending at s1[i-1] and s2[j-1]
        int[][] dp = new int[n + 1][m + 1];
        int maxLength = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                // If characters match, extend the substring length
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    maxLength = Math.max(maxLength, dp[i][j]);
                } else {
                    dp[i][j] = 0; // reset if characters don't match
                }
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {
        String s1 = "ABCDGH";
        String s2 = "ACDGHR";
        System.out.println(longestCommonSubstring(s1, s2)); // Output: 4

        s1 = "abc";
        s2 = "acb";
        System.out.println(longestCommonSubstring(s1, s2)); // Output: 1

        s1 = "YZ";
        s2 = "yz";
        System.out.println(longestCommonSubstring(s1, s2)); // Output: 0
    }
}
