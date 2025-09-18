package com.example.demo;
import jakarta.persistence.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class College {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String location;   

    @OneToMany(mappedBy = "college", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Certificate> certificates;

    public College() {
    	
    }

    public College(Long id, String name, String location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }

    // Getters & Setters
    public Long getId() {
    	return id; 
    }
    public void setId(Long id) {
    	this.id = id; 
    }

    public String getName() {
    	return name; 
    }
    public void setName(String name) {
    	this.name = name; 
    }

    public String getLocation() {
    	return location; 
    }
    public void setLocation(String location) {
    	this.location = location; 
    }

	@Override
	public String toString() {
		return "College [id=" + id + ", name=" + name + ", location=" + location + ", certificates=" + certificates
				+ "]";
	}
    
    
}
