package java8practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeSalary {
    public static void main(String arg[]){

        List<Employee>element = Arrays.asList(
          new Employee(1,"simmi",80000,"IT"),
          new Employee(2,"sachin",70000,"HR"),
          new Employee(3,"krishna",45000,"IT")
        );
        Map<String, List<Employee>> name = element.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println(name);


    }
}
