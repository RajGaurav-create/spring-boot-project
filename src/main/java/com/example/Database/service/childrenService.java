package com.example.Database.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Database.Entity.Children;
import com.example.Database.repo.chilrenRepo;
@Service
public class childrenService {

	chilrenRepo chilren;
    @Autowired
	public childrenService(chilrenRepo chilren) {
		super();
		this.chilren = chilren;
	}
    
    public List<Children> getAllChildren(){
    	return chilren.findAll();
    }
    
    public Children getChildren(int id) {
    	return chilren.findById(id).orElse(null);
    }
    
    public void deleteChildren(int id) {
    	chilren.deleteById(id);
    }
    
    public void InsertChildren(String name, String Location) {
    	Children ch = new Children(name,Location);
    	chilren.save(ch);
    	
    }
}
