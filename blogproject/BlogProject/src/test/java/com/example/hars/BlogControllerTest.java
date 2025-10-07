package com.example.hars;



import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.example.hars.controller.BlogController;
import com.example.hars.model.Blog;
import com.example.hars.repository.BlogRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class BlogControllerTest {

    @Mock
    private BlogRepository repo;

    @InjectMocks
    private BlogController controller;

    private Blog blog1, blog2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        blog1 = new Blog(1, "Alice", "Java", "Spring Boot basics");
        blog2 = new Blog(2, "Bob", "Python", "Flask tutorial");
    }

    @Test
    void testAddData() {
        when(repo.save(blog1)).thenReturn(blog1);
        Blog saved = controller.addData(blog1);
        assertEquals(blog1.getName(), saved.getName());
        verify(repo, times(1)).save(blog1);
    }

    @Test
    void testShowAllData() {
        when(repo.findAll()).thenReturn(Arrays.asList(blog1, blog2));
        List<Blog> blogs = controller.showAllData();
        assertEquals(2, blogs.size());
        verify(repo, times(1)).findAll();
    }

    @Test
    void testShowDataById() {
        when(repo.findById(1)).thenReturn(Optional.of(blog1));
        Optional<Blog> result = controller.showDataById(1);
        assertTrue(result.isPresent());
        assertEquals("Alice", result.get().getName());
    }

    @Test
    void testUpdateData() {
        Blog updatedDetails = new Blog(0, "Alice Updated", "Java", "Spring Boot Advanced");
        when(repo.findById(1)).thenReturn(Optional.of(blog1));
        when(repo.save(any(Blog.class))).thenReturn(blog1);

        Blog updated = controller.updateData(1, updatedDetails);
        assertEquals("Alice Updated", updated.getName());
        verify(repo, times(1)).save(blog1);
    }

    @Test
    void testDeleteData() {
        doNothing().when(repo).deleteById(1);
        String response = controller.deleteData(1);
        assertEquals("data deleted:1", response);
        verify(repo, times(1)).deleteById(1);
    }
}
