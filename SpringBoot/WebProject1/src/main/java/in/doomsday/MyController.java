package in.doomsday;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
	@GetMapping("/message")
   public String printMessag() {
	   return "Welcome to WebService";
   }
}
