package com.vcube.nakurijobportal.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="jobs")
@Data
public class Jobs {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String title;
	private String company;
	private String location;
}
