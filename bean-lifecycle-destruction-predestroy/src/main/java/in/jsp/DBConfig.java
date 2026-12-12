package in.jsp;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
@Component
public class DBConfig {
	@PostConstruct
   void initialiseDB() {
	   System.out.println("initialise DB");
   }
	@PreDestroy
	void closeDbResource() {
		System.out.println("releasing resource");
	}
}
