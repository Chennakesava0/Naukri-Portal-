package com.vcube.nakurijobportal.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;

@Entity
@Table(name="application",uniqueConstraints = @UniqueConstraint (columnNames = {"User_id","Jobs_id"}))
@Data
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
    
    @ManyToOne
    private User user;
    
    @ManyToOne
    private Jobs jobs;
}
