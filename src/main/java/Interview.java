import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Interview {

    public static void main(String[] args) {
        //Minimum Coins to Make a Value (Coin Change I)
        //Problem Statement:
        //Given an array coins[] representing coin denominations and an integer amount, return the minimum number of coins required to make up that amount. If it’s not possible, return -1.
        //
        //Input:
        //
        //coins = [1, 2, 5], amount = 11
        //Output:
        //
        //3 // (5 + 5 + 1)

        String str = "a";
        String[] split = str.split("");
        Arrays.stream(split)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .forEach(i-> System.out.print(i.getKey()+i.getValue()));

    }
}


