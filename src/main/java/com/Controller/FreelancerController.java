package com.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Model.Project;
import com.Service.FreelancerService;

@RestController
public class FreelancerController {

	@Autowired
	private final FreelancerService freelancerService;

	 public FreelancerController(FreelancerService freelancerService) {
	        this.freelancerService = freelancerService;
	 }
	 
	 @GetMapping("/freelancer/java-projects")
	 public List<Project> getProjects()
	 {
		 return freelancerService.fetchJavaProjects();
	 }
	 
}
	 
