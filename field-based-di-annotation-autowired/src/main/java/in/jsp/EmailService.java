package in.jsp;

import org.springframework.stereotype.Component;

@Component
public class EmailService {
  void sendEmail() {
	  System.out.println("Email sent Successful");
  }
}
