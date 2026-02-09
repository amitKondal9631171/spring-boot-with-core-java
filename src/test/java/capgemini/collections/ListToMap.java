package capgemini.collections;

import java.util.*;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class ListToMap {

    public static void main(String[] args) {

        List<String> list = List.of("Kondal","Amit","Seema","Devi");

        Function<String,Integer> key = String::length;
        Function<String, String> value = String::valueOf;
        BinaryOperator<String> mergeBinaryOperatorFunction = (v1, v2) -> v1 + " : " + v2;
       Map<Integer, String> map = list.stream()
                        .collect(
                                Collectors.toMap(

                                        key , value, mergeBinaryOperatorFunction

                                )
                        );


        System.out.println(map);

     }

}
