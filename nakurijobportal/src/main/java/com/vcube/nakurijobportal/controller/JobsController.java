package com.vcube.nakurijobportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.nakurijobportal.exception.DuplicateApplicationException;
import com.vcube.nakurijobportal.model.Application;
import com.vcube.nakurijobportal.model.Jobs;
import com.vcube.nakurijobportal.model.User;
import com.vcube.nakurijobportal.service.JobsService;

@RestController
@RequestMapping("/jobs")
public class JobsController {
    
	@Autowired
	JobsService jobsService;
	
	@PostMapping("/insertjobs")
	Jobs postJobsInfo(@RequestBody Jobs jobs) {
		return jobsService.postJobs(jobs);
	}
	
	@PostMapping("/insertUsers")
	User createUserInfo(@RequestBody User user) {
		return jobsService.createUser(user);
	}
	
	@PostMapping("/apply")
	
	Application apply(@RequestParam Long userId,@RequestParam Long jobsId) throws DuplicateApplicationException {
		return jobsService.applyJobs(userId, jobsId);
	}
	
	@GetMapping
	Page<Jobs> getJobs(
			           @RequestParam (defaultValue = "")String location,
			           @RequestParam (defaultValue = "0")int page,
			           @RequestParam (defaultValue = "5")int size ){
		return jobsService.getJobs(location, page, size);
	}
}
