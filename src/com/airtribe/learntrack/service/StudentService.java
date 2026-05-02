package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;

public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Overloaded — with email
    public Student addStudent(String firstName, String lastName, String email, String batch) {
        InputValidator.validateNotEmpty(firstName, "First name");
        InputValidator.validateNotEmpty(lastName, "Last name");
        InputValidator.validateNotEmpty(batch, "Batch");
        InputValidator.validateEmail(email);

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, email, batch);
        studentRepository.save(student);
        return student;
    }

    // Overloaded — without email
    public Student addStudent(String firstName, String lastName, String batch) {
        InputValidator.validateNotEmpty(firstName, "First name");
        InputValidator.validateNotEmpty(lastName, "Last name");
        InputValidator.validateNotEmpty(batch, "Batch");

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, batch);
        studentRepository.save(student);
        return student;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student findStudentById(int id) {
        Student student = studentRepository.findById(id);
        if (student == null) {
            throw new EntityNotFoundException("Student with ID " + id + " not found.");
        }
        return student;
    }

    public void deactivateStudent(int id) {
        Student student = findStudentById(id);
        if (!student.isActive()) {
            throw new InvalidInputException("Student with ID " + id + " is already inactive.");
        }
        student.setActive(false);
    }

    public void updateStudent(int id, String firstName, String lastName, String email, String batch) {
        Student student = findStudentById(id);
        if (firstName != null && !firstName.trim().isEmpty()) student.setFirstName(firstName);
        if (lastName  != null && !lastName.trim().isEmpty())  student.setLastName(lastName);
        if (email     != null && !email.trim().isEmpty())     student.setEmail(email);
        if (batch     != null && !batch.trim().isEmpty())     student.setBatch(batch);
    }
}
