package com.vcube.nakurijobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.nakurijobportal.model.Application;

@Repository
public interface ApplicationRepository extends JpaRepository<Application,Long>{

	Boolean existsByUserIdAndJobsId(Long userId,Long jobsId);
}
