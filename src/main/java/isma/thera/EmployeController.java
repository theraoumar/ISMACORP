package isma.thera;


import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employees")
public class EmployeController {

	@Autowired
	private EmployeRepository employeerepo;
	
	@GetMapping
	public String index(Model model){
		model.addAttribute("employees",employeerepo.findAll());
		return "home";
		/*return employeerepo.findAll();*/
	}
	
	@GetMapping("/add")
	public String Ajouter(Model model) {
	    model.addAttribute("emp1", new Employe());
	    return "add";
	}

	
	@PostMapping("/add")
	public String AddEmployer(@ModelAttribute Employe emp1) {
		employeerepo.save(emp1);
		return "redirect:/employees";
	}
	
	@GetMapping("/delete/{id}")
	public String deleteemployee(@PathVariable Long id) {
		employeerepo.deleteById(id);
		return "redirect:/employees";
	}
	
	@GetMapping("/update/{id}")
	public String updateemployee(@PathVariable Long id, Model model) {
		Employe emp1 = employeerepo.findById(id).orElseThrow(
				() -> new IllegalArgumentException("employee not found"));
		model.addAttribute("employee",emp1);
		return "edit";
	}

	@PostMapping("/update/{id}")
	public String UpdateEmployer(@PathVariable Long id,@ModelAttribute Employe emp1) {
		emp1.setId(id);
		employeerepo.save(emp1);
		return "redirect:/employees";
	}
	
	@GetMapping("/details/{id}")
	public String detailEmployee(@PathVariable Long id, Model model) {
	    Employe emp1 = employeerepo.findById(id)
	        .orElseThrow(() -> new IllegalArgumentException("Employee not found"));
	    model.addAttribute("employee", emp1);
	    return "show";
	}

}




