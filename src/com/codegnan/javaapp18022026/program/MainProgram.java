package com.codegnan.javaapp18022026.program;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

import com.codegnan.javaapp18022026.operation.Employee;

public class MainProgram {

	public static void main(String[] args) {
		Employee employee1 = new Employee();
		
		employee1.setEmployeeId(101);
		employee1.setFirstName("Shahadath");
		employee1.setLastName("Mohammad");
		
		Employee employee2 = new Employee(102, "Rohit", "Sharma");
		Employee employee3 = new Employee(103, "Akram", "Khan");
		Employee employee4 = new Employee(104, "virat", "kholi");
		Employee employee5 = new Employee(105, "Rishan", "Riyaz");
		
		/*HashSet employeesSet = new HashSet();
		employeesSet.add(employee1);
		employeesSet.add(employee2);
		employeesSet.add(employee3);
		employeesSet.add(employee4);
		employeesSet.add(employee5);
		
		for(Object obj : employeesSet) {
			Employee employee = (Employee) obj;
			
			int employeeId = employee.getEmployeeId();
			String firstName = employee.getFirstName();
			String lastName = employee.getLastName();
			
		    System.out.println("Employee ID: "+ employeeId);
		    System.out.println("First Name: "+ firstName);
		    System.out.println("Last Name: "+ lastName);
		    System.out.println();
			
		}*/
		
		/*LinkedHashSet employeesSet2 = new LinkedHashSet();
		
		employeesSet2.add(employee1);
		employeesSet2.add(employee2);
		employeesSet2.add(employee3);
		employeesSet2.add(employee4);
		employeesSet2.add(employee5);*/
		
		TreeSet employeesSet3 = new TreeSet();
		employeesSet3.add(employee2);
		employeesSet3.add(employee1);
		employeesSet3.add(employee4);
		employeesSet3.add(employee3);
		employeesSet3.add(employee5);
		
		
		for(Object obj : employeesSet3) {
			Employee employee = (Employee) obj;
			
			int employeeId = employee.getEmployeeId();
			String firstName = employee.getFirstName();
			String lastName = employee.getLastName();
			
		    System.out.println("Employee ID: "+ employeeId);
		    System.out.println("First Name: "+ firstName);
		    System.out.println("Last Name: "+ lastName);
		    System.out.println();
			
		}
	
	}

}
