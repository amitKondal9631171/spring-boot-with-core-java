package capgemini.java8.streams;

import capgemini.entities.Employee;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class LazyTest {


    static List<Employee> empList = Arrays.asList(
            new Employee(2, "Rohit", "IT", 2000),
            new Employee(1, "Amit", "IT", 1000),
            new Employee(3, "Sita", "HR", 3000)
    );


    public static void main(String[] args) {



        Stream<Employee> employeeStream = empList.stream().filter(employee -> {

            System.out.println("Proof of stream is lazy or not. ");

            return employee.getSalary()>1200;
        });


        //We will get this out put and will not get the message written inside filter because filter will not executed without the terminal operation.
        System.out.println("Stream created, but has it filtered yet?");




    }


}
