package in.jsp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {
   
	@Bean 
	public Demo demo() {
		return new Demo();
	}
}
