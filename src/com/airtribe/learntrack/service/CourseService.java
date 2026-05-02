package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;

public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course addCourse(String courseName, String description, int durationInWeeks) {
        InputValidator.validateNotEmpty(courseName, "Course name");
        InputValidator.validateNotEmpty(description, "Description");
        InputValidator.validatePositive(durationInWeeks, "Duration");

        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, courseName, description, durationInWeeks);
        courseRepository.save(course);
        return course;
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course findCourseById(int id) {
        Course course = courseRepository.findById(id);
        if (course == null) {
            throw new EntityNotFoundException("Course with ID " + id + " not found.");
        }
        return course;
    }

    public void toggleCourseStatus(int id) {
        Course course = findCourseById(id);
        course.setActive(!course.isActive());
    }

    public void updateCourse(int id, String courseName, String description, int durationInWeeks) {
        Course course = findCourseById(id);
        if (courseName    != null && !courseName.trim().isEmpty())    course.setCourseName(courseName);
        if (description   != null && !description.trim().isEmpty())   course.setDescription(description);
        if (durationInWeeks > 0)                                       course.setDurationInWeeks(durationInWeeks);
    }
}
