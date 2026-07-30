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
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    // Repositories (in-memory storage)
    private static final StudentRepository studentRepository = new StudentRepository();
    private static final CourseRepository courseRepository = new CourseRepository();
    private static final EnrollmentRepository enrollmentRepository = new EnrollmentRepository();

    // Services (business logic)
    private static final StudentService studentService = new StudentService(studentRepository);
    private static final CourseService courseService = new CourseService(courseRepository);
    private static final EnrollmentService enrollmentService =
            new EnrollmentService(enrollmentRepository, studentRepository, courseRepository);

    public static void main(String[] args) {
        System.out.println("Welcome to " + AppConstants.APP_NAME);
        boolean running = true;

        while (running) {
            printMainMenu();
            int choice = readMenuChoice();

            try {
                switch (choice) {
                    case MenuOptions.MAIN_STUDENT_MENU -> studentMenu();
                    case MenuOptions.MAIN_COURSE_MENU -> courseMenu();
                    case MenuOptions.MAIN_ENROLLMENT_MENU -> enrollmentMenu();
                    case MenuOptions.MAIN_EXIT -> {
                        running = false;
                        System.out.println("Thanks!");
                    }
                    default -> System.out.println("Invalid option. Please choose again.");
                }
            } catch (EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InvalidInputException e) {
                System.out.println("Invalid input: " + e.getMessage());
            }
        }
        scanner.close();
    }

    // ---------- Main Menu ----------

    private static void printMainMenu() {
        System.out.println("\n===== " + AppConstants.APP_NAME + " =====");
        System.out.println(MenuOptions.MAIN_STUDENT_MENU + ". Student Management");
        System.out.println(MenuOptions.MAIN_COURSE_MENU + ". Course Management");
        System.out.println(MenuOptions.MAIN_ENROLLMENT_MENU + ". Enrollment Management");
        System.out.println(MenuOptions.MAIN_EXIT + ". Exit");
        System.out.print("Choose an option: ");
    }

    // ---------- Student Menu ----------

    private static void studentMenu() throws EntityNotFoundException {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Student Management ---");
            System.out.println(MenuOptions.STUDENT_ADD + ". Add new student");
            System.out.println(MenuOptions.STUDENT_VIEW_ALL + ". View all students");
            System.out.println(MenuOptions.STUDENT_SEARCH_BY_ID + ". Search student by ID");
            System.out.println(MenuOptions.STUDENT_DEACTIVATE + ". Deactivate a student");
            System.out.println(MenuOptions.STUDENT_BACK + ". Back to main menu");
            System.out.print("Choose an option: ");
            int choice = readMenuChoice();

            switch (choice) {
                case MenuOptions.STUDENT_ADD -> addStudentFlow();
                case MenuOptions.STUDENT_VIEW_ALL -> viewAllStudents();
                case MenuOptions.STUDENT_SEARCH_BY_ID -> searchStudentById();
                case MenuOptions.STUDENT_DEACTIVATE -> deactivateStudentFlow();
                case MenuOptions.STUDENT_BACK -> back = true;
                default -> System.out.println("Invalid option. Please choose again.");
            }
        }
    }

    private static void addStudentFlow() {
        System.out.print("First name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last name: ");
        String lastName = scanner.nextLine();
        System.out.print("Email (leave blank to skip): ");
        String email = scanner.nextLine();
        System.out.print("Batch: ");
        String batch = scanner.nextLine();

        Student student;
        if (InputValidator.isNullOrEmpty(email)) {
            student = studentService.addStudent(firstName, lastName, batch);
        } else {
            student = studentService.addStudent(firstName, lastName, email, batch);
        }
        System.out.println("Added: " + student);
    }

    private static void viewAllStudents() {
        List<Student> students = studentService.listStudents();
        if (students.isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void searchStudentById() throws EntityNotFoundException {
        System.out.print("Enter student ID: ");
        int id = InputValidator.parseIntSafe(scanner.nextLine());
        Student student = studentService.findStudentById(id);
        System.out.println("Found: " + student);
    }

    private static void deactivateStudentFlow() throws EntityNotFoundException {
        System.out.print("Enter student ID to deactivate: ");
        int id = InputValidator.parseIntSafe(scanner.nextLine());
        studentService.deactivateStudent(id);
        System.out.println("Student " + id + " deactivated.");
    }

    // ---------- Course Menu ----------

    private static void courseMenu() throws EntityNotFoundException {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Course Management ---");
            System.out.println(MenuOptions.COURSE_ADD + ". Add new course");
            System.out.println(MenuOptions.COURSE_VIEW_ALL + ". View all courses");
            System.out.println(MenuOptions.COURSE_TOGGLE_ACTIVE + ". Activate/Deactivate a course");
            System.out.println(MenuOptions.COURSE_BACK + ". Back to main menu");
            System.out.print("Choose an option: ");
            int choice = readMenuChoice();

            switch (choice) {
                case MenuOptions.COURSE_ADD -> addCourseFlow();
                case MenuOptions.COURSE_VIEW_ALL -> viewAllCourses();
                case MenuOptions.COURSE_TOGGLE_ACTIVE -> toggleCourseFlow();
                case MenuOptions.COURSE_BACK -> back = true;
                default -> System.out.println("Invalid option. Please choose again.");
            }
        }
    }

    private static void addCourseFlow() {
        System.out.print("Course name: ");
        String name = scanner.nextLine();
        System.out.print("Description (leave blank to skip): ");
        String description = scanner.nextLine();
        System.out.print("Duration in weeks: ");
        int weeks = InputValidator.parseIntSafe(scanner.nextLine());

        Course course;
        if (InputValidator.isNullOrEmpty(description)) {
            course = courseService.addCourse(name, weeks);
        } else {
            course = courseService.addCourse(name, description, weeks);
        }
        System.out.println("Added: " + course);
    }

    private static void viewAllCourses() {
        List<Course> courses = courseService.listCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses yet.");
            return;
        }
        for (Course c : courses) {
            System.out.println(c);
        }
    }

    private static void toggleCourseFlow() throws EntityNotFoundException {
        System.out.print("Enter course ID to active/deactive status: ");
        int id = InputValidator.parseIntSafe(scanner.nextLine());
        courseService.toggleCourseActive(id);
        System.out.println("Course " + id + " status changed.");
    }

    // ---------- Enrollment Menu ----------

    private static void enrollmentMenu() throws EntityNotFoundException {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Enrollment Management ---");
            System.out.println(MenuOptions.ENROLLMENT_ADD + ". Enroll a student in a course");
            System.out.println(MenuOptions.ENROLLMENT_VIEW_FOR_STUDENT + ". View enrollments for a student");
            System.out.println(MenuOptions.ENROLLMENT_MARK_COMPLETED + ". Mark enrollment as completed");
            System.out.println(MenuOptions.ENROLLMENT_MARK_CANCELLED + ". Mark enrollment as cancelled");
            System.out.println(MenuOptions.ENROLLMENT_BACK + ". Back to main menu");
            System.out.print("Choose an option: ");
            int choice = readMenuChoice();

            switch (choice) {
                case MenuOptions.ENROLLMENT_ADD -> enrollStudentFlow();
                case MenuOptions.ENROLLMENT_VIEW_FOR_STUDENT -> viewEnrollmentsForStudent();
                case MenuOptions.ENROLLMENT_MARK_COMPLETED -> markCompletedFlow();
                case MenuOptions.ENROLLMENT_MARK_CANCELLED -> markCancelledFlow();
                case MenuOptions.ENROLLMENT_BACK -> back = true;
                default -> System.out.println("Invalid option. Please choose again.");
            }
        }
    }

    private static void enrollStudentFlow() throws EntityNotFoundException {
        System.out.print("Student ID: ");
        int studentId = InputValidator.parseIntSafe(scanner.nextLine());
        System.out.print("Course ID: ");
        int courseId = InputValidator.parseIntSafe(scanner.nextLine());
        Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
        System.out.println("Enrolled: " + enrollment);
    }

    private static void viewEnrollmentsForStudent() {
        System.out.print("Student ID: ");
        int studentId = InputValidator.parseIntSafe(scanner.nextLine());
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsForStudent(studentId);
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for this student.");
            return;
        }
        for (Enrollment e : enrollments) {
            System.out.println(e);
        }
    }

    private static void markCompletedFlow() throws EntityNotFoundException {
        System.out.print("Enrollment ID: ");
        int id = InputValidator.parseIntSafe(scanner.nextLine());
        enrollmentService.markCompleted(id);
        System.out.println("Enrollment " + id + " marked COMPLETED.");
    }

    private static void markCancelledFlow() throws EntityNotFoundException {
        System.out.print("Enrollment ID: ");
        int id = InputValidator.parseIntSafe(scanner.nextLine());
        enrollmentService.markCancelled(id);
        System.out.println("Enrollment " + id + " marked CANCELLED.");
    }

    // ---------- Shared input helper ----------

    private static int readMenuChoice() {
        try {
            return InputValidator.parseIntSafe(scanner.nextLine());
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage());
            return -1; // falls through to "Invalid option" in the caller's switch
        }
    }
}
