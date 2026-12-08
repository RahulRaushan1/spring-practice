package in.jsp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class Config {
	@Bean(initMethod="initialiseDB")
	public DBService dbService() {
		return new DBService();
	}
		

}
 