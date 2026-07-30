package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.List;

public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course addCourse(String name, String description, int durationInWeeks) {
        Course course = new Course(IdGenerator.getNextCourseId(), name, description, durationInWeeks);
        courseRepository.add(course);
        return course;
    }

    // Overloaded: default description when none supplied
    public Course addCourse(String name, int durationInWeeks) {
        return addCourse(name, "No description provided", durationInWeeks);
    }

    public List<Course> listCourses() {
        return courseRepository.findAll();
    }

    public Course findCourseById(int id) throws EntityNotFoundException {
        return courseRepository.findById(id);
    }

    public void toggleCourseActive(int id) throws EntityNotFoundException {
        Course course = courseRepository.findById(id);
        course.setActive(!course.isActive());
    }
}
