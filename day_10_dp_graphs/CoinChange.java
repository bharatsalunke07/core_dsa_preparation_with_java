import java.util.Arrays;

public class CoinChange {

    static int coinChange(int[] coins, int amount) {

        if (amount < 0) {
            throw new IllegalArgumentException(
                "Amount cannot be negative."
            );
        }

        int[] dp = new int[amount + 1];

        Arrays.fill(dp, amount + 1);

        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {

            for (int coin : coins) {

                if (coin > 0 && coin <= i) {

                    dp[i] = Math.min(
                        dp[i],
                        dp[i - coin] + 1
                    );
                }
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];
    }

    public static void main(String[] args) {

        int[] coins = {1, 2, 5};

        int amount = 11;

        System.out.println(
            "Minimum coins: " +
            coinChange(coins, amount)
        );
    }
}