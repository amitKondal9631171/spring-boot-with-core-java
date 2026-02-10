package capgemini.exam.scb.streams;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class RemoveDuplicates {

    public static void main(String[] args) throws IOException {
        String path = "C:\\Users\\Amit Kondal\\Desktop\\TableList.txt";

        try (Stream<String> lines = Files.lines(Path.of(path))) {
            lines.filter(name -> !name.matches("^mz_[0-9a-f]+_.+"))
                    .sorted()
                    .forEach(System.out::println);
        }
    }
}
