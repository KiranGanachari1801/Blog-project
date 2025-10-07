package com.example.hars.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.hars.model.Blog;
//import com.example.hars.model.Employee;
import com.example.hars.repository.BlogRepository;

@RestController
@RequestMapping("api/blogs")
public class BlogController {
	@Autowired
	private BlogRepository repo;
	
	@PostMapping
	public Blog addData(@RequestBody Blog blog) {
		return repo.save(blog);
	}
	
	@GetMapping
	public List<Blog> showAllData(){
		return repo.findAll();
	}
@GetMapping("/{id}")
public Optional<Blog> showDataById(@PathVariable("id") int id){
	return repo.findById(id);
}
@PutMapping("/{id}")
	public Blog updateData(@PathVariable("id") Integer id,@RequestBody Blog details) {
		Blog existing = repo.findById(id).orElse(null);
		if(existing!=null) {
			existing.setName(details.getName());
			existing.setTopic(details.getTopic());
			existing.setContent(details.getContent());
			return repo.save(existing);
		}
return null;
}
@DeleteMapping("/{id}")
public String deleteData(@PathVariable("id") Integer id) {
	repo.deleteById(id);
	return "data deleted:"+id;
}


}



