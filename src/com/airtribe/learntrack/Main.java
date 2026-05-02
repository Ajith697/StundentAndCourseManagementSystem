package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static StudentService studentService;
    private static CourseService courseService;
    private static EnrollmentService enrollmentService;

    public static void main(String[] args) {
        StudentRepository studentRepository     = new StudentRepository();
        CourseRepository courseRepository       = new CourseRepository();
        EnrollmentRepository enrollmentRepository = new EnrollmentRepository();

        studentService   = new StudentService(studentRepository);
        courseService    = new CourseService(courseRepository);
        enrollmentService = new EnrollmentService(enrollmentRepository, studentRepository, courseRepository);

        System.out.println("==========================================");
        System.out.println("  Welcome to " + AppConstants.APP_NAME + " v" + AppConstants.VERSION);
        System.out.println("==========================================");

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt();
            switch (choice) {
                case MenuOptions.STUDENT_MANAGEMENT:
                    handleStudentMenu();
                    break;
                case MenuOptions.COURSE_MANAGEMENT:
                    handleCourseMenu();
                    break;
                case MenuOptions.ENROLLMENT_MANAGEMENT:
                    handleEnrollmentMenu();
                    break;
                case MenuOptions.EXIT:
                    running = false;
                    System.out.println(AppConstants.EXIT_MESSAGE);
                    break;
                default:
                    System.out.println("Invalid option. Please enter 0-3.");
            }
        }
        scanner.close();
    }

    // ─── Menus ────────────────────────────────────────────────────────────────

    private static void printMainMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    private static void handleStudentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n----- STUDENT MANAGEMENT -----");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Deactivate Student");
            System.out.println("5. Update Student");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            int choice = readInt();
            switch (choice) {
                case MenuOptions.ADD_STUDENT:          addStudent();          break;
                case MenuOptions.VIEW_ALL_STUDENTS:    viewAllStudents();     break;
                case MenuOptions.SEARCH_STUDENT_BY_ID: searchStudentById();   break;
                case MenuOptions.DEACTIVATE_STUDENT:   deactivateStudent();   break;
                case MenuOptions.UPDATE_STUDENT:       updateStudent();       break;
                case MenuOptions.BACK:                 back = true;           break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private static void handleCourseMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n----- COURSE MANAGEMENT -----");
            System.out.println("1. Add New Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Toggle Course Status (Activate/Deactivate)");
            System.out.println("4. Search Course by ID");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            int choice = readInt();
            switch (choice) {
                case MenuOptions.ADD_COURSE:           addCourse();           break;
                case MenuOptions.VIEW_ALL_COURSES:     viewAllCourses();      break;
                case MenuOptions.TOGGLE_COURSE_STATUS: toggleCourseStatus();  break;
                case MenuOptions.SEARCH_COURSE_BY_ID:  searchCourseById();    break;
                case MenuOptions.BACK:                 back = true;           break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private static void handleEnrollmentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n----- ENROLLMENT MANAGEMENT -----");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. View Enrollments for Student");
            System.out.println("3. Mark Enrollment as Completed");
            System.out.println("4. Cancel Enrollment");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            int choice = readInt();
            switch (choice) {
                case MenuOptions.ENROLL_STUDENT:              enrollStudent();              break;
                case MenuOptions.VIEW_ENROLLMENTS_BY_STUDENT: viewEnrollmentsByStudent();   break;
                case MenuOptions.MARK_ENROLLMENT_COMPLETED:   markEnrollmentCompleted();    break;
                case MenuOptions.CANCEL_ENROLLMENT:           cancelEnrollment();           break;
                case MenuOptions.BACK:                        back = true;                  break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    // ─── Student Actions ──────────────────────────────────────────────────────

    private static void addStudent() {
        System.out.println("\n-- Add New Student --");
        System.out.print("First Name : ");
        String firstName = scanner.nextLine().trim();
        System.out.print("Last Name  : ");
        String lastName = scanner.nextLine().trim();
        System.out.print("Email      : ");
        String email = scanner.nextLine().trim();
        System.out.print("Batch      : ");
        String batch = scanner.nextLine().trim();
        try {
            Student student = studentService.addStudent(firstName, lastName, email, batch);
            System.out.println("Student added: " + student);
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllStudents() {
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n-- All Students (" + students.size() + ") --");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void searchStudentById() {
        System.out.print("Enter Student ID: ");
        int id = readInt();
        try {
            System.out.println(studentService.findStudentById(id));
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deactivateStudent() {
        System.out.print("Enter Student ID to deactivate: ");
        int id = readInt();
        try {
            studentService.deactivateStudent(id);
            System.out.println("Student deactivated successfully.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        int id = readInt();
        try {
            studentService.findStudentById(id);
            System.out.println("Leave blank to keep the existing value.");
            System.out.print("New First Name : ");
            String firstName = scanner.nextLine().trim();
            System.out.print("New Last Name  : ");
            String lastName = scanner.nextLine().trim();
            System.out.print("New Email      : ");
            String email = scanner.nextLine().trim();
            System.out.print("New Batch      : ");
            String batch = scanner.nextLine().trim();
            studentService.updateStudent(id, firstName, lastName, email, batch);
            System.out.println("Student updated: " + studentService.findStudentById(id));
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ─── Course Actions ───────────────────────────────────────────────────────

    private static void addCourse() {
        System.out.println("\n-- Add New Course --");
        System.out.print("Course Name     : ");
        String courseName = scanner.nextLine().trim();
        System.out.print("Description     : ");
        String description = scanner.nextLine().trim();
        System.out.print("Duration (weeks): ");
        int duration = readInt();
        try {
            Course course = courseService.addCourse(courseName, description, duration);
            System.out.println("Course added: " + course);
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        System.out.println("\n-- All Courses (" + courses.size() + ") --");
        for (Course c : courses) {
            System.out.println(c);
        }
    }

    private static void toggleCourseStatus() {
        System.out.print("Enter Course ID to toggle status: ");
        int id = readInt();
        try {
            courseService.toggleCourseStatus(id);
            Course c = courseService.findCourseById(id);
            System.out.println("Course status is now: " + (c.isActive() ? "ACTIVE" : "INACTIVE"));
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchCourseById() {
        System.out.print("Enter Course ID: ");
        int id = readInt();
        try {
            System.out.println(courseService.findCourseById(id));
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ─── Enrollment Actions ───────────────────────────────────────────────────

    private static void enrollStudent() {
        System.out.print("Enter Student ID : ");
        int studentId = readInt();
        System.out.print("Enter Course ID  : ");
        int courseId = readInt();
        try {
            Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
            System.out.println("Enrolled: " + enrollment);
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewEnrollmentsByStudent() {
        System.out.print("Enter Student ID: ");
        int studentId = readInt();
        try {
            List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
            if (enrollments.isEmpty()) {
                System.out.println("No enrollments found for student " + studentId + ".");
            } else {
                System.out.println("\n-- Enrollments for Student " + studentId + " --");
                for (Enrollment e : enrollments) {
                    System.out.println(e);
                }
            }
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void markEnrollmentCompleted() {
        System.out.print("Enter Enrollment ID: ");
        int id = readInt();
        try {
            enrollmentService.markCompleted(id);
            System.out.println("Enrollment marked as COMPLETED.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void cancelEnrollment() {
        System.out.print("Enter Enrollment ID: ");
        int id = readInt();
        try {
            enrollmentService.cancelEnrollment(id);
            System.out.println("Enrollment CANCELLED.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ─── Input Helper ─────────────────────────────────────────────────────────

    private static int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input — please enter a number.");
            return -1;
        }
    }
}
