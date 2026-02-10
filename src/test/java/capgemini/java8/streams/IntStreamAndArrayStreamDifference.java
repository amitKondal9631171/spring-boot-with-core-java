package capgemini.java8.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class IntStreamAndArrayStreamDifference {


    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5,6,7,8,9,10};

        //When need to work with indexes
        List<Integer> reverserArray = IntStream.range(0, arr.length)
                .mapToObj(index -> arr[arr.length - 1 - index])
                .toList();

        System.out.println(reverserArray);


        //When need to work with array values and not indexes
        Integer[] valuesSquare = Arrays.stream(arr)
                .boxed()    // used to convert primitive to object.
                .map(value -> value * value)
                .toArray(Integer[]::new);

        System.out.println(Arrays.toString(valuesSquare));

    }


}
