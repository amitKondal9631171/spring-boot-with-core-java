package interview;

import java.util.*;
import java.util.stream.Collectors;

public class FlatMap {

    public static void main(String[] args) {

        Map<String, Map<String, Integer>> data = new HashMap<>();

        data.put("College", Map.of(
                "Students", 1200,
                "Teachers", 80
        ));

        data.put("Employee", Map.of(
                "Permanent", 300,
                "Contract", 150
        ));


        System.out.println(data);
        /*
            Visually, this is:
                College  -> { Students=1200, Teachers=80 }
                Employee -> { Permanent=300, Contract=150 }
         */

        List<String> result =
                data.entrySet()
                        .stream()
                        .flatMap(outerEntry ->
                                outerEntry.getValue()
                                        .entrySet()
                                        .stream()
                                        .map(innerEntry ->
                                                outerEntry.getKey() + ":" +
                                                        innerEntry.getKey() + "=" +
                                                        innerEntry.getValue()
                                        )
                        )
                        .collect(Collectors.toList());

        System.out.println(result);
    }

}
