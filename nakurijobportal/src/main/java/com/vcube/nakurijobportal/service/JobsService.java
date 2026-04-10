package com.vcube.nakurijobportal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.vcube.nakurijobportal.exception.DuplicateApplicationException;
import com.vcube.nakurijobportal.model.Application;
import com.vcube.nakurijobportal.model.Jobs;
import com.vcube.nakurijobportal.model.User;
import com.vcube.nakurijobportal.repository.ApplicationRepository;
import com.vcube.nakurijobportal.repository.JobsRepository;
import com.vcube.nakurijobportal.repository.UserRepository;

@Service
public class JobsService {
    
	@Autowired
	UserRepository userRepo;
	
	@Autowired
	JobsRepository jobsRepo;
	
	@Autowired
	ApplicationRepository applicationRepo;
	
	public User createUser(User user) {
		return userRepo.save(user);
	}
	
	public Jobs postJobs(Jobs jobs) {
		return jobsRepo.save(jobs);
	}
	
	public Application applyJobs(Long userId,Long jobsId) throws DuplicateApplicationException {
		
		if(applicationRepo.existsByUserIdAndJobsId(userId, jobsId)) {
			throw new DuplicateApplicationException("Already Applied for this Job");
		}
		User user = userRepo.findById(userId).orElseThrow();
		Jobs jobs = jobsRepo.findById(jobsId).orElseThrow();
		
		Application app = new Application();
		
		app.setUser(user);
		app.setJobs(jobs);
		
		return applicationRepo.save(app);
		}
	
	public Page<Jobs> getJobs(String location,int page,int size){
		return jobsRepo.findByLocationContaining(location, PageRequest.of(page, size));
	}
}
