package com.vcube.nakurijobportal.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.nakurijobportal.model.Jobs;

@Repository
public interface JobsRepository extends JpaRepository<Jobs,Long>{

	Page<Jobs> findByLocationContaining(String location,Pageable pageable);
}
