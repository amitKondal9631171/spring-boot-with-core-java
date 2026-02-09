package capgemini.java8.streams;

import capgemini.entities.Employee;

import java.util.List;

public class AlterObject {


    public static void main(String[] args) {

        //We will alter object while processing stream.

        List<Employee> empList = Constants.empList;

        empList.forEach(emp -> {
            emp.setFirstName(emp.getFirstName().toUpperCase());
            emp.setDepartment(emp.getDepartment().toLowerCase());
        });

        empList.forEach(employee -> System.out.println(employee.getFirstName() + " : " + employee.getDepartment()));
    }
}
