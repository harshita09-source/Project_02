package in.ashokit;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import in.ashokit.binding.Student;
import in.ashokit.entity.StudentEntity;
import in.ashokit.repository.StudentRepository;

@Controller
public class StudentController {
	@Autowired
	private StudentRepository repo;
	@GetMapping("/")
	
	
	public String loadForm(Model model) {
		
		loadFormData(model);
		
		
		
		return "index";
		
	}
	private void loadFormData(Model model) {
		List<String> coursesList = new ArrayList<>();
		coursesList.add("java");
		coursesList.add("DevOps");
		coursesList.add("AWS");
		coursesList.add("python");
		
		List<String> timingsList = new ArrayList<>();
		timingsList.add("Morning");
		timingsList.add("Evening");
		timingsList.add("Afternoon");
		
		Student student = new Student();
		
		
		model.addAttribute("courses",coursesList);
		model.addAttribute("timings",timingsList);
		model.addAttribute("student",student);
	}
	//method to save student form data
	@PostMapping("/save")
	public String handleSubmit(Student s,Model model) {
		System.out.println(s);
		
		StudentEntity entity = new StudentEntity();
		//copy data from binding object to entity object
		
		BeanUtils.copyProperties(s, entity);
		
		entity.setTimings(Arrays.toString(s.getTimings()));
		
		repo.save(entity);
		
		model.addAttribute("msg","Student saved");
		
		loadFormData(model);
		
		return "index";
		
	}
	
    //method to display saved students data
	@GetMapping("/viewStudents")
	public String getStudentsData(Model model) {
		
		List<StudentEntity> studentsList= repo.findAll();
		
		model.addAttribute("students",studentsList);
		
		return "data";
		
	}
	
}