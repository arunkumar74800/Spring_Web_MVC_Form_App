package in.ashokit.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import in.ashokit.binding.Student;
import in.ashokit.entity.StudentEntity;
import in.ashokit.repo.StudentRepository;

@Controller
public class StudentController {
	
	@Autowired
	private StudentRepository repo;
	
	//method to load student form
	@GetMapping("/")
	public String LoadForm(Model model) {
		LoadFormData(model);
		
		
		return "index";
	}
	
	// method to save student from data
	@PostMapping("/save")
	public String handleSubmit(Student s, Model model) {
		System.out.println(s);
		
		//logic to save
		StudentEntity entity= new StudentEntity();
		//copy data from binding obj to entity obj
		BeanUtils.copyProperties(s,entity);
		entity.setTiming(Arrays.toString(s.getTiming()));
		repo.save(entity);
		
		model.addAttribute("msg", "Student Saved");
		
		LoadFormData(model);
		
		
		return "index";
	}

	private void LoadFormData(Model model) {
		List<String> coursesList = new ArrayList<>();
		coursesList.add("Java");
		coursesList.add("DevOops");
		coursesList.add("AWS");
		coursesList.add("C++");
		
		List<String> timingsList = new ArrayList<>();
		timingsList.add("Morning");
		timingsList.add("Afternoon");
		timingsList.add("Evening");
		
		Student students = new Student();
		
		model.addAttribute("courses", coursesList);
		model.addAttribute("timings", timingsList);
		model.addAttribute("student", students);
	}
	
	//method to display saved student data

}
