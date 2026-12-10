package in.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class OrderService {
   private EmailService service;
   
   @Autowired
   void setService(EmailService service) {
	   this.service = service;
   }
   
   void placeOrder() {
	   service.sendEmail();
   }

   public final EmailService getService() {
	return service;
   }

   
 
   
}
