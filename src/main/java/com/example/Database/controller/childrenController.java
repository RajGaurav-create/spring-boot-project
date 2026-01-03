package com.example.Database.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Database.Entity.Children;
import com.example.Database.service.childrenService;
@RestController
@RequestMapping("/api")
public class childrenController {
	
	childrenService service;
    @Autowired
	public childrenController(childrenService service) {
		super();
		this.service = service;
	}
    @GetMapping("/child")
    public List<Children> getallChildren(){
    	return service.getAllChildren();
    }
    @GetMapping("/child/{uid}")
    public Children getchild(@PathVariable("uid") int id) {
    	return service.getChildren(id);
    }
    @DeleteMapping("/child/{id}")
    public void deletechild(@PathVariable int id) {
    	 service.deleteChildren(id);
    	 System.out.println("Student deleted Succsefully");
    }
    
    @PostMapping("insert")
    public void insert(@RequestBody Children child ) {
    	      service.InsertChildren(child.getName(), child.getLocation());
    	      System.out.println("Student Inserted Successfully");
    }
    @PutMapping("/child/{id}")
    public String update(@RequestBody Children child, @PathVariable int id) {
    	       Children chil = getchild(id);
    	       chil.setName(child.getName());
    	       chil.setLocation(child.getLocation());
    	       insert(chil);
    	       return "record is inserted";
    }
    
	
	

}
