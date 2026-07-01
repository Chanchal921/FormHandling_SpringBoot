package com.example.demo.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.dao.Student;
import com.example.demo.dto.studentdto;
import com.example.demo.repository.StudentRepo;

import jakarta.validation.Valid;


@Controller
public class StudentController {
	
	@Autowired
	private StudentRepo sr;
	@GetMapping("/")
	public String putdata(Model model) {
		formrepeateddata(model);
		return "index";
	}
	@GetMapping("/normal")
	@ResponseBody
	public String simple() {
		return "u are welcomed";
	}
	private void formrepeateddata(Model model) {
		List<String> coursesList = new ArrayList<>();
		coursesList.add("Java");
		coursesList.add("DevOps");
		coursesList.add("AWS");
		coursesList.add("Python");

		List<String> timingsList = new ArrayList<>();
		timingsList.add("Morning");
		timingsList.add("Afternoon");
		timingsList.add("Evening");

		model.addAttribute("courses", coursesList);
		model.addAttribute("timings", timingsList);
		model.addAttribute("mssg",new studentdto());
	}
	@PostMapping("/save")
	public String datastore(@Valid studentdto st,BindingResult result,Model md) {
		if (result.hasErrors()) {
		    formrepeateddata(md);   
		    return "index";
		}
		System.out.println(st);
		Student sentity = new Student();
		BeanUtils.copyProperties(st, sentity);
		sentity.setTimings(Arrays.toString(st.getTimings()));
		sr.save(sentity);
		md.addAttribute("ms","Data saved succesfully!");
		formrepeateddata(md);
		return "redirect:/";
	}
	@GetMapping("/viewStudent")
	public String viewData(Model model) {
		List<Student> stdao = sr.findAll();
		model.addAttribute("done",stdao);
		return "data";
	}

}
