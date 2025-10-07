package com.example.hars.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hars.model.Blog;

public interface BlogRepository extends JpaRepository<Blog, Integer>{
	

}
