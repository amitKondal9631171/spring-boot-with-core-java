package capgemini.collections.stacks;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseString {


    public static void main(String[] args) {
        String input = "AmitimAm";


        String reverseString = IntStream.range(0, input.length())
                .mapToObj(index -> String.valueOf(input.charAt(input.length() - 1 - index)))
                .collect(Collectors.joining());
        System.out.println(reverseString);
    }
}
