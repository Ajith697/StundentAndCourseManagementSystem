package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.List;

public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             StudentRepository studentRepository,
                             CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository    = studentRepository;
        this.courseRepository     = courseRepository;
    }

    public Enrollment enrollStudent(int studentId, int courseId) {
        Student student = studentRepository.findById(studentId);
        if (student == null) {
            throw new EntityNotFoundException("Student with ID " + studentId + " not found.");
        }
        if (!student.isActive()) {
            throw new InvalidInputException("Cannot enroll an inactive student.");
        }

        Course course = courseRepository.findById(courseId);
        if (course == null) {
            throw new EntityNotFoundException("Course with ID " + courseId + " not found.");
        }
        if (!course.isActive()) {
            throw new InvalidInputException("Cannot enroll in an inactive course.");
        }

        List<Enrollment> existing = enrollmentRepository.findByStudentId(studentId);
        for (Enrollment e : existing) {
            if (e.getCourseId() == courseId && e.getStatus() == EnrollmentStatus.ACTIVE) {
                throw new InvalidInputException("Student is already actively enrolled in this course.");
            }
        }

        int id = IdGenerator.getNextEnrollmentId();
        String enrollmentDate = LocalDate.now().toString();
        Enrollment enrollment = new Enrollment(id, studentId, courseId, enrollmentDate);
        enrollmentRepository.save(enrollment);
        return enrollment;
    }

    public List<Enrollment> getEnrollmentsByStudent(int studentId) {
        Student student = studentRepository.findById(studentId);
        if (student == null) {
            throw new EntityNotFoundException("Student with ID " + studentId + " not found.");
        }
        return enrollmentRepository.findByStudentId(studentId);
    }

    public void markCompleted(int enrollmentId) {
        Enrollment enrollment = findEnrollmentById(enrollmentId);
        if (enrollment.getStatus() == EnrollmentStatus.CANCELLED) {
            throw new InvalidInputException("Cannot complete a cancelled enrollment.");
        }
        enrollment.setStatus(EnrollmentStatus.COMPLETED);
    }

    public void cancelEnrollment(int enrollmentId) {
        Enrollment enrollment = findEnrollmentById(enrollmentId);
        if (enrollment.getStatus() == EnrollmentStatus.COMPLETED) {
            throw new InvalidInputException("Cannot cancel an already completed enrollment.");
        }
        enrollment.setStatus(EnrollmentStatus.CANCELLED);
    }

    private Enrollment findEnrollmentById(int id) {
        Enrollment enrollment = enrollmentRepository.findById(id);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment with ID " + id + " not found.");
        }
        return enrollment;
    }
}
