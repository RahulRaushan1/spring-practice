package in.jsp;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class DBService {
	@PostConstruct
	public void intializeDb() {
	  System.out.println("Db initialized");
  }
}
