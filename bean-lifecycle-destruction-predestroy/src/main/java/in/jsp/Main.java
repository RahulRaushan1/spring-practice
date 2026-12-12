package in.jsp;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
public static void main(String[] args) {
	ConfigurableApplicationContext ac = new AnnotationConfigApplicationContext(Config.class);
	ac.close();
}
}
