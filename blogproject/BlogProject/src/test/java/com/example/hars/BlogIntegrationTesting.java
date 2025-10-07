package com.example.hars;


import com.example.hars.model.Blog;
import com.example.hars.repository.BlogRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class BlogIntegrationTest {

    @Autowired
    private BlogRepository repo;

    @Test
    void testSaveAndFindAll() {
        Blog blog = new Blog(0, "Integration", "Testing", "H2 database test");
        repo.save(blog);

        List<Blog> blogs = repo.findAll();
        assertFalse(blogs.isEmpty());
        assertEquals("Integration", blogs.get(0).getName());
    }

    @Test
    void testFindById() {
        Blog blog = new Blog(0, "Integration", "Testing", "H2 database test");
        Blog saved = repo.save(blog);
        Blog found = repo.findById(saved.getId()).orElse(null);
        assertNotNull(found);
        assertEquals(saved.getName(), found.getName());
    }

    @Test
    void testUpdate() {
        Blog blog = new Blog(0, "Old Name", "Topic", "Content");
        Blog saved = repo.save(blog);

        saved.setName("New Name");
        Blog updated = repo.save(saved);

        assertEquals("New Name", updated.getName());
    }

    @Test
    void testDelete() {
        Blog blog = new Blog(0, "To Delete", "Topic", "Content");
        Blog saved = repo.save(blog);

        repo.deleteById(saved.getId());
        assertTrue(repo.findById(saved.getId()).isEmpty());
    }
}
