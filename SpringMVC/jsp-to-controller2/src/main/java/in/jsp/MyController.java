package in.jsp;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MyController {
	@PostMapping("/show")
    public String receiveData(@ModelAttribute User user) {
    	System.out.println(user);
    	return "Result.jsp";
    }
}
