package com.example.Database.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Database.Entity.Children;
@Repository
public interface chilrenRepo extends JpaRepository<Children,Integer>{

}
