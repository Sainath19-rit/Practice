package com.EmployeeStream;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class EmployeewithStreams {
	static class Employee{
		private int id;
		private String name;
		private String department;
		private double salary;
		
		//Constructor
		public  Employee(int id, String name, String department, double salary) {
			this.id=id;
			this.name=name;
			this.department=department;
			this.salary=salary;
			
		}
		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getDepartment() {
			return department;
		}

		public void setDepartment(String department) {
			this.department = department;
		}

		public double getSalary() {
			return salary;
		}

		public void setSalary(double salary) {
			this.salary = salary;
		}
		@Override
	    public String toString() {
	        return "Employee{" +
	                "id=" + id +
	                ", name='" + name + '\'' +
	                ", department='" + department + '\'' +
	                ", salary=" + salary +
	                '}';
	    }
		
	}

	public static void main(String[] args) {
		
		/*List<Employee> employees=new ArrayList<>();
		employees.add(new Employee(1, "Sainath", "IT", 80000));
		employees.add(new Employee(2, "Rahul", "CSE", 70000));
		employees.add(new Employee(2, null, "HR", 50000));
        employees.add(new Employee(3, "Ravi", "IT", 90000));
        employees.add(new Employee(4, null, "HR", 60000));
        employees.add(new Employee(5, "Kiran", "Finance", 70000));
        
        System.out.println(employees);*/
		List<Employee> employees = List.of(
			    new Employee(1, "Sainath", "IT", 80000),
			    new Employee(2, null, "HR", 50000),
			    new Employee(3, "Ravi", "IT", 90000),
			    new Employee(4, null, "HR", 60000),
			    new Employee(5, "Kiran", "Finance", 70000)
			);
		
		//filter employees with non null values
		List<Employee> notnull = employees.stream().filter(n->n.getName()!=null)
				                 .collect(Collectors.toList());
		System.out.println(notnull);
		
		//filter employees with null names
		List<Employee> nullnames=employees.stream().filter(e->e.getName()==null)
				                 .collect(Collectors.toList());
		System.out.println(nullnames);
		
		//filter employees with IT department
		List<Employee> dep = employees.stream().filter(n->"IT".equals(n.getDepartment()))
				             .collect(Collectors.toList());
		System.out.println(dep);
		
		//get only employee names
		List<String> names=employees.stream().map(n->n.getName()).filter(e->e!=null).collect(Collectors.toList());
		System.out.println(names);
		
		//sort employees by salary in Ascending
		List<Employee>ss= employees.stream().sorted(Comparator.comparing(Employee::getSalary))
				             .collect(Collectors.toList());
		System.out.println(ss);
		
		//sort employees by salary descending
		List<Employee> des = employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed())
				             .collect(Collectors.toList());
		System.out.println(des);
		
		//find Highest paid employee
		Optional<Employee>highpaid = employees.stream().max(Comparator.comparing(Employee::getSalary));
		System.out.println(highpaid);
		
		//Average Salary of Employee
		double avgSalary = employees.stream()
		        .mapToDouble(Employee::getSalary)
		        .average()
		        .orElse(0);
		System.out.println(avgSalary);
		
		//group employees by department
		Map<String,List<Employee>>Bydep= employees.stream()
				      .collect(Collectors.groupingBy(Employee::getDepartment));
		System.out.println(Bydep);
		
		//Counting Employees in each departments
		Map<String, Long> counting=employees.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
		System.out.println(counting);
		
		//Check if any employee salaray is greater than 1lakh
		boolean high = employees.stream().anyMatch(e->e.getSalary()>100000);
		System.out.println(high);
		
		//Partion employess based on salaries
		Map<Boolean, List<Employee>>partition = employees.stream()
				               .collect(Collectors.partitioningBy(e->e.getSalary()>70000));
		System.out.println(partition);
		
		
		
		

	}

}
