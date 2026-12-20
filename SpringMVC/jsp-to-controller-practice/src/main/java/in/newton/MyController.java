//package in.newton;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//
//import jakarta.servlet.http.HttpServletRequest;
//
//@Controller
//public class MyController {
//	@PostMapping("/send")
//	public String sendData(HttpServletRequest request, Model model) {
//		String empNameString = request.getParameter("ename");
//		String empIdString = request.getParameter("eid");
//		String empSalary = request.getParameter("esalary");
//		String empDepartmentString = request.getParameter("edept");
//		model.addAttribute("ename", empNameString);
//		model.addAttribute("eid", empIdString);
//		model.addAttribute("esalary", empSalary);
//		model.addAttribute("edept", empDepartmentString);
//		return "empResult.jsp";
//	}
//	@GetMapping("/form")
//	public String form() {
//		return "EmpForm.jsp";
//	}
//}

package in.newton;

import jakarta.persistence.*;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class MyController {
	@GetMapping("/form")
	public String form() {
		return "EmpForm";
	}
	
	@PostMapping("/empResult")
	public String sendData(
			@RequestParam("ename") String ename, 
			@RequestParam("eid") int eid, 
			@RequestParam("esalary") double esalary,
			@RequestParam("edept") String edept, Model model) {
		
		Employee emp = new Employee();

		emp.setEid(eid);
		emp.setEname(ename);
		emp.setEsalary(esalary);
		emp.setEdept(edept);
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("myUnit");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		try {
			et.begin();
			em.persist(emp);
			et.commit();
		} catch (Exception e) {
			if (et.isActive()) {
				et.rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
			emf.close();
		}
		model.addAttribute("ename", ename);
		model.addAttribute("eid", eid);
		model.addAttribute("esalary", esalary);
		model.addAttribute("edept", edept);
		return "empResult";
	}
}