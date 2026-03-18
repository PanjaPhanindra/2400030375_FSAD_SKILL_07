package com.klu.CourseManagementSystem.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klu.CourseManagementSystem.entity.Course;
import com.klu.CourseManagementSystem.repository.CourseRepository;

@Service
public class CourseService {

    @Autowired
    private CourseRepository repo;

    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    public Course getCourse(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Course addCourse(Course c) {
        return repo.save(c);
    }

    public Course updateCourse(Long id, Course c) {
        c.setCourseId(id);
        return repo.save(c);
    }

    public void deleteCourse(Long id) {
        repo.deleteById(id);
    }

    public List<Course> searchByTitle(String title) {
        return repo.findByTitle(title);
    }
}