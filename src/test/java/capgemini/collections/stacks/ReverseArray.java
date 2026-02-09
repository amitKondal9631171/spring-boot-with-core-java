package capgemini.collections.stacks;

import java.util.Arrays;
import java.util.List;
import java.util.Stack;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseArray {


    public static void main(String[] args) {
        int[] input = {4,3,1,3,5,4,3,5,6,7,8};


        //logic(input);

        //using stream
     /*  List<Integer> reverseList =  IntStream.range(0 , input.length)
                       .mapToObj(index -> input[input.length - 1 - index])
                               .toList();
*/
        List<Integer> reverseList =  Arrays.stream(input,  0, input.length -1)
                                .boxed()
                                .toList();
        System.out.println(reverseList);
    }

    private static void logic(int[] input) {
        for(int k = 0; k < input.length / 2  ; k++){

            int lastIndex = (input.length - k) - 1;

            int frontValue = input[k];
            int rareValue = input[lastIndex];
            input[k] = rareValue;
            input[lastIndex] = frontValue;
        }
        System.out.println("Reverse Array: " + Arrays.toString(input));
    }


}
