package com.klu.CourseManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.klu.CourseManagementSystem.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
	List<Course> findByTitle(String title);
}