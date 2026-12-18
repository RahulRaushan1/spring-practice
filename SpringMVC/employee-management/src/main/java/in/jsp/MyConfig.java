package in.jsp;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@ComponentScan
public class MyConfig {
	
	@Bean
	public EntityManagerFactory entityManagerFactory() {
		return Persistence.createEntityManagerFactory("dev");
	}
	
	
	@Bean
	public InternalResourceViewResolver viewResolver() {

	    InternalResourceViewResolver resolver =
	            new InternalResourceViewResolver();

	    resolver.setPrefix("/WEB-INF/views/");
	    resolver.setSuffix(".jsp");

	    return resolver;
	}
}
