package collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Employ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Employee> e =new ArrayList<>();
		
		e.add(new Employee(1,"sailu",1000.00));
		e.add(new Employee(2,"hema",2000.00));
		e.add(new Employee(3,"meg",3000.00));
		e.add(new Employee(4,"navya",4000.00));
		e.add(new Employee(5,"keerthi",1000.00));
		e.add(new Employee(6,"mythri",2000.00));
		e.add(new Employee(7,"nadhi",5000.00));
		e.add(new Employee(8,"srilu",6000.00));
		e.add(new Employee(9,"karthika",4000.00));
		e.add(new Employee(10,"anusha",1000.00));
		
		for(Employee emp:e) {
			System.out.println(emp);
		}
		System.out.println("--------------------------");
		for(Employee emp:e) {
			if(emp.getSal()>1000) {
				System.out.println(emp);
			}
		}
		e.stream()
		   .filter(a->a.getSal()>1000)
		   .forEach(emp->System.out.println(emp));
		   //.forEach(System.out::println);
		e.stream().filter(a -> a.getId()==10);
		Optional<Employee> data= e.stream()
				.filter(a -> a.getId()== 11)
				.findFirst();
		if(data.isPresent()) {
			   System.out.println(data.get());
			   
		   }
	       else {
	    	   System.out.println("data not found");
	       }
		e.stream()
		   .map(f -> f.getSal()+500)
		   .forEach(System.out::println);
		double totalsalary=e.stream()
		   .map(c -> c.getSal()).reduce((a,b)->a+b)
		   .get(); //total salary sum
		System.out.println(totalsalary);
	    List<Object>groupofnames=e.stream()
		   .map(Employee::getName)
		   .collect(Collectors.toList());
		 System.out.println(groupofnames);
	}

}