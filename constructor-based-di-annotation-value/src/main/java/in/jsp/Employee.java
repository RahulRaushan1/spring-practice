package in.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee {
   private int id;
   private String name;
   double salary;
   
   public Employee( @Value("101") int  id , @Value("Rahul")String name, @Value("1000") double salary) {
	   this.id = id;
	   this.name= name;
	   this.salary = salary;
   }

   public final int getId() {
	return id;
   }


   public final String getName() {
	return name;
   }


   public final double getSalary() {
	return salary;
   }

  
   
}
