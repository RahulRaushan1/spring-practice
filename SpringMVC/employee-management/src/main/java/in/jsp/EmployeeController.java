package in.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;

/*
@Controller
public class EmployeeController {
	@GetMapping("/employee")
    public String returnData(Model model) {
    	Employee e = new Employee();
    	e.setName("Rishav");
    	e.setSalary(10000);
    	model.addAttribute("employee",e);
    	return"employee";      
    }
 */   

//@Controller
//public class EmployeeController {
//	@GetMapping("/employee")
//    public String returnData(ModelMap modelmap) {
//    	Employee e = new Employee();
//    	e.setName("Rishav");
//    	e.setSalary(10000);
//    	modelmap.addAttribute("employee",e);
//    	return"employee";      
//    }

@Controller
public class EmployeeController {
	
	
	private EntityManagerFactory emf;
	
	public EmployeeController(EntityManagerFactory emf) {
		this.emf = emf;
	}
	@GetMapping("/insertEmployee")
	public String insertEmployee() {
		return "form.jsp";
	}

//	@GetMapping("/employee")
//    public ModelAndView returnData(ModelAndView model) {
//    	Employee e = new Employee();
//    	e.setName("Rishav");
//    	e.setSalary(10000);
//    	model.addObject("employee",e);
//    	model.setViewName("employee.jsp");
//    	return model;      
//    	
//    }
	
	
	@PostMapping("/employee")
	public String addEmployee(HttpServletRequest request,Model model) {
		String name = request.getParameter("name");
		String dept = request.getParameter("dept");
		String salary = request.getParameter("salary");
		Employee e = new Employee();
		e.setName(name);
		e.setDept(dept);
		e.setSalary(Double.parseDouble(salary));
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.persist(e);
		et.commit();
		model.addAttribute("message","Record Inserted Successfully");
		return "result.jsp";			
		
	}
}
 








