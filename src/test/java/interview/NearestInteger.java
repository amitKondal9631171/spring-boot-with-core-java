package interview;

import java.util.Arrays;
import java.util.Comparator;

public class NearestInteger {


    public static void main(String[] args) {
        int[] arr = {8, 10, 3, 7, 15, 20};
        int target = 9;


        int nearestWithSmallestNearestOne =
                Arrays.stream(arr)
                        .boxed()
                        .min(
                                Comparator.
                                            comparingInt((Integer x) -> Math.abs(x - target))
                                            .thenComparingInt(x -> x)
                        )
                                .orElseThrow();


        System.out.println(nearestWithSmallestNearestOne);

        int nearestWithGreatestNearestOne =
                Arrays.stream(arr)
                        .boxed()
                        .min(
                                Comparator.
                                        comparingInt((Integer x) -> Math.abs(x - target))
                                        .thenComparingInt(x -> -x)
                        )
                        .orElseThrow();


        System.out.println(nearestWithGreatestNearestOne);

    }

}
