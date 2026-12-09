import java.util.*;

/** Dynamic programming patterns. */
public class DynamicProgramming {
    // 1. Coin change: minimum number of coins — O(amount * number of coins)
    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1]; Arrays.fill(dp, amount + 1); dp[0] = 0;
        for (int x = 1; x <= amount; x++)
            for (int coin : coins) if (coin <= x) dp[x] = Math.min(dp[x], dp[x - coin] + 1);
        return dp[amount] > amount ? -1 : dp[amount];
    }

    // 2. Longest increasing subsequence — O(n log n)
    public static int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length]; int size = 0;
        for (int x : nums) {
            int l = 0, r = size;
            while (l < r) { int m = l + (r - l) / 2; if (tails[m] < x) l = m + 1; else r = m; }
            tails[l] = x; if (l == size) size++;
        }
        return size;
    }

    // 3. 0/1 Knapsack — O(n * capacity), each item used at most once
    public static int knapsack(int[] weights, int[] values, int capacity) {
        int[] dp = new int[capacity + 1];
        for (int i = 0; i < weights.length; i++)
            for (int c = capacity; c >= weights[i]; c--)
                dp[c] = Math.max(dp[c], values[i] + dp[c - weights[i]]);
        return dp[capacity];
    }

    // 4. Edit distance — O(m*n)
    public static int editDistance(String a, String b) {
        int m = a.length(), n = b.length(); int[][] dp = new int[m + 1][n + 1];
        for (int i = 0; i <= m; i++) dp[i][0] = i;
        for (int j = 0; j <= n; j++) dp[0][j] = j;
        for (int i = 1; i <= m; i++) for (int j = 1; j <= n; j++) {
            if (a.charAt(i - 1) == b.charAt(j - 1)) dp[i][j] = dp[i - 1][j - 1];
            else dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
        }
        return dp[m][n];
    }

    // 5. Word break — O(n^2) average with HashSet lookup
    public static boolean wordBreak(String s, List<String> words) {
        Set<String> dict = new HashSet<>(words);
        boolean[] dp = new boolean[s.length() + 1]; dp[0] = true;
        for (int i = 1; i <= s.length(); i++)
            for (int j = 0; j < i; j++)
                if (dp[j] && dict.contains(s.substring(j, i))) { dp[i] = true; break; }
        return dp[s.length()];
    }
}
