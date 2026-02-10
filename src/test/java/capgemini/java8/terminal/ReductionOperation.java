package capgemini.java8.terminal;

import capgemini.entities.Employee;

import java.util.*;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ReductionOperation {
    static List<Employee> empList = Arrays.asList(
            new Employee(2, "Rohit", "IT", 2000),
            new Employee(1, "Amit", "IT", 5000),
            new Employee(3, "Sita", "HR", 3000)
    );

    public static void main(String[] args) {

        BinaryOperator<Employee> maxBy = (e1, e2) -> e1.getSalary() > e2.getSalary() ? e1 : e2;

        //reduce is a way to take a stream of elements and combine them step by step into a single result, using an operation you define.
        empList.stream().reduce( maxBy ).ifPresent(emp -> System.out.println("Max salary: "+emp.getFirstName())); // Max salary employee reduce = squish many elements → one.

        //Min salary employee
        empList.stream().reduce( (e1, e2) -> e1.getSalary() < e2.getSalary() ? e1 : e2 )
                        .ifPresent(emp -> System.out.println("Min salary: "+emp.getFirstName())); // Min salary employee

        Employee maxSalaryEmp = empList.stream()
                .max(Comparator.comparingInt(Employee::getSalary))
                .orElse(null);

        assert maxSalaryEmp != null;
        System.out.println(maxSalaryEmp.getSalary());

        List<String> words = List.of("Spring", "Boot", "Rocks");
        String sentence = words.stream()
                .reduce("", (a, b) -> a + "-" + b); // we can do the same with collectors.joining but that minimum flexiblity. Using reduce we can provide custom logic.
        System.out.println(sentence);


        Map<String, Long> employeeLongMap = empList.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()))
                .entrySet().stream().sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (v1,v2) -> v1, LinkedHashMap::new));

        System.out.println(employeeLongMap);
    }
}
