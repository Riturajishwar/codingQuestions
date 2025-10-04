package com.example.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

public class CoinChange {

    public static String Coinchange(int[] coins, int amount){
        int[] dp = new int[amount +1 ];
        int[] prevCoin = new int [amount + 1];
        Arrays.fill(dp, amount + 1);
        Arrays.fill(prevCoin, -1);

        dp[0] = 0;
        IntStream.rangeClosed(1, amount).forEach(i->
                Arrays.stream(coins).forEach(coin -> {
                    if(coin <= i && dp[i-coin] + 1 < dp[i]){
                        dp[i] = dp[i-coin] + 1;
                        prevCoin[i] = coin;
                    }
                }));

        if (dp[amount] > amount){
            return "-1 not possible";
        }
        List<Integer> usedcoins = new ArrayList<>();
        int curr = amount;
        while (curr>0){
            usedcoins.add(prevCoin[curr]);
            curr -= prevCoin[curr];
        }

        Collections.reverse(usedcoins);
        return dp[amount] + "(" + String.join("+" ,
                usedcoins.stream().map(String::valueOf).toArray(String[]::new)) + ")";
    }

    public static void main(String[] args) {
        int[] coins = {1,2,5,10};
        int amount = 11;
        String coinchange = Coinchange(coins, amount);
        System.out.println(coinchange);
    }
}
