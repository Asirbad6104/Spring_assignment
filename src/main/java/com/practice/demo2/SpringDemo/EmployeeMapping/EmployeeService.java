package com.practice.demo2.SpringDemo.EmployeeMapping;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
public class EmployeeService {
	private List<Employee> newEmp = new ArrayList<>();
	public void addEmployee(Employee e) {
		newEmp.add(e);
		
	}
	
	public List<Employee> getEmployeeByDepartMent(String dept){
		 return newEmp.stream()
                 .filter(e -> e.getDept() != null && e.getDept().equalsIgnoreCase(dept))
                 .collect(Collectors.toList());
		
	}
	
	public Employee	getTopPaidEmployee() {
		return newEmp.stream().max(Comparator.comparingDouble(Employee ::getSalary))
				.orElse(null);
	}
	
	public Map<String, List<Employee>> groupByDepartMent(){
		 return newEmp.stream()
                 .filter(e -> e.getDept() != null)
                 .collect(Collectors.groupingBy(Employee::getDept));	}

}
