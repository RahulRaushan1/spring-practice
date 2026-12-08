package in.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
	@Autowired
  private EmailService emailService;
  
  public void placeOrder() {
	  System.out.println("Order Placed");
	  emailService.sendEmail();
  }
}
